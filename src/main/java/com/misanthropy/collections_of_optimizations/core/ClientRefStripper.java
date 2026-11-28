package com.misanthropy.collections_of_optimizations.core;

import org.objectweb.asm.Handle;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.InvokeDynamicInsnNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.MultiANewArrayInsnNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;

/**
 * Dedicated servers only. Some mods keep client-only code (particle factories, renderers, screens) inside lambdas
 * of a class that also runs on the server. Loading that class on a server makes the JVM resolve the client classes
 * and NeoForge refuses with "Attempted to load class ... for invalid dist DEDICATED_SERVER", so the server never
 * starts. Those methods can only ever run on a client, so on a server their bodies are replaced by an empty return.
 */
public final class ClientRefStripper {
    private static final Logger LOGGER = LoggerFactory.getLogger("CoO");
    private static final String[] CLIENT_PREFIXES = {
            "net/minecraft/client/",
            "net/neoforged/neoforge/client/",
            "com/mojang/blaze3d/",
    };

    private ClientRefStripper() {
    }

    public static void strip(ClassNode node, String extraClientPrefix) {
        int stripped = 0;
        for (MethodNode method : node.methods) {
            if ("<init>".equals(method.name) || "<clinit>".equals(method.name) || method.instructions == null || method.instructions.size() == 0) {
                continue;
            }
            if (!referencesClient(method, extraClientPrefix)) {
                continue;
            }
            emptyBody(method);
            stripped++;
        }
        if (stripped > 0) {
            LOGGER.info("[CoO] Emptied {} client-only method(s) of {} for the dedicated server", stripped, node.name);
        }
    }

    private static boolean isClient(String text, String extra) {
        if (text == null) {
            return false;
        }
        for (String prefix : CLIENT_PREFIXES) {
            if (text.contains(prefix)) {
                return true;
            }
        }
        return extra != null && text.contains(extra);
    }

    private static boolean referencesClient(MethodNode method, String extra) {
        if (isClient(method.desc, extra) || isClient(method.signature, extra)) {
            return true;
        }
        for (AbstractInsnNode insn : method.instructions) {
            if (insn instanceof MethodInsnNode m) {
                if (isClient(m.owner, extra) || isClient(m.desc, extra)) {
                    return true;
                }
            } else if (insn instanceof FieldInsnNode f) {
                if (isClient(f.owner, extra) || isClient(f.desc, extra)) {
                    return true;
                }
            } else if (insn instanceof TypeInsnNode t) {
                if (isClient(t.desc, extra)) {
                    return true;
                }
            } else if (insn instanceof MultiANewArrayInsnNode a) {
                if (isClient(a.desc, extra)) {
                    return true;
                }
            } else if (insn instanceof LdcInsnNode l) {
                if (l.cst instanceof Type type && isClient(type.getDescriptor(), extra)) {
                    return true;
                }
            } else if (insn instanceof InvokeDynamicInsnNode indy) {
                if (isClient(indy.desc, extra)) {
                    return true;
                }
                for (Object arg : indy.bsmArgs) {
                    if (arg instanceof Handle h && (isClient(h.getOwner(), extra) || isClient(h.getDesc(), extra))) {
                        return true;
                    }
                    if (arg instanceof Type t && isClient(t.getDescriptor(), extra)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private static void emptyBody(MethodNode method) {
        InsnList body = new InsnList();
        Type returnType = Type.getReturnType(method.desc);
        switch (returnType.getSort()) {
            case Type.VOID -> body.add(new InsnNode(Opcodes.RETURN));
            case Type.BOOLEAN, Type.BYTE, Type.CHAR, Type.SHORT, Type.INT -> {
                body.add(new InsnNode(Opcodes.ICONST_0));
                body.add(new InsnNode(Opcodes.IRETURN));
            }
            case Type.LONG -> {
                body.add(new InsnNode(Opcodes.LCONST_0));
                body.add(new InsnNode(Opcodes.LRETURN));
            }
            case Type.FLOAT -> {
                body.add(new InsnNode(Opcodes.FCONST_0));
                body.add(new InsnNode(Opcodes.FRETURN));
            }
            case Type.DOUBLE -> {
                body.add(new InsnNode(Opcodes.DCONST_0));
                body.add(new InsnNode(Opcodes.DRETURN));
            }
            default -> {
                body.add(new InsnNode(Opcodes.ACONST_NULL));
                body.add(new InsnNode(Opcodes.ARETURN));
            }
        }
        method.instructions = body;
        method.tryCatchBlocks = new ArrayList<>();
        method.localVariables = null;
        method.visibleLocalVariableAnnotations = null;
        method.invisibleLocalVariableAnnotations = null;
        method.maxStack = 2;
    }
}

package com.h1ggsk.inteltexturepatch;

import nilloader.api.lib.mini.MiniTransformer;
import nilloader.api.lib.mini.PatchContext;
import nilloader.api.lib.mini.PatchContext.SearchResult;
import nilloader.api.lib.mini.annotation.Patch;

@Patch.Class("es")
public class IntelTexturePatchTransformer extends MiniTransformer {
    @Patch.Method("a(I)V")
    public void patchSetActiveTexture(PatchContext ctx) {
        boolean insertedAnything = false;

        ctx.jumpToStart();
        SearchResult s = ctx.search(INVOKESTATIC("org/lwjgl/opengl/ARBMultitexture", "glActiveTextureARB", "(I)V"));
        while (s.isSuccessful()) {
            s.jumpBefore();
            IntelTexturePatch.log.info("Inserting es.b before ARB.glActiveTextureARB at pointer: " + ctx.getPointer());
            ctx.add(ILOAD(0));
            ctx.add(INVOKESTATIC("es", "b", "(I)V"));
            insertedAnything = true;
            s = s.next();
        }

        ctx.jumpToStart();
        s = ctx.search(INVOKESTATIC("org/lwjgl/opengl/GL13", "glActiveTexture", "(I)V"));
        while (s.isSuccessful()) {
            s.jumpBefore();
            IntelTexturePatch.log.info("Inserting es.b before GL13.glActiveTexture at pointer: " + ctx.getPointer());
            ctx.add(ILOAD(0));
            ctx.add(INVOKESTATIC("es", "b", "(I)V"));
            insertedAnything = true;
            s = s.next();
        }

        if (!insertedAnything) {
            throw new IllegalStateException(
                    "Could not find any glActiveTexture call in es.a(int). " +
                            "Enable -Dnil.debug.dumpMethodCodeOnSearchFailure=true for more info."
            );
        }
    }
}

package com.h1ggsk.inteltexturepatch;

import nilloader.api.ClassTransformer;
import nilloader.api.ModRemapper;
import nilloader.api.NilLogger;

public class IntelTexturePatch implements Runnable {
	public static final NilLogger log = NilLogger.get("IntelTexturePatch");
	@Override
	public void run() {
		log.info("Hello from IntelTexturePatch!");
		ModRemapper.setTargetMapping("default");
		ClassTransformer.register(new IntelTexturePatchTransformer());
	}
}

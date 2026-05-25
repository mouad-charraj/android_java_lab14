package com.example.lab14.cache;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public final class CacheStore_mouad {

    private CacheStore_mouad() {}

    public static void write_mouad(Context context_mouad, String fileName_mouad, String content_mouad) throws Exception {
        File file_mouad = new File(context_mouad.getCacheDir(), fileName_mouad);
        try (FileOutputStream fos_mouad = new FileOutputStream(file_mouad)) {
            fos_mouad.write(content_mouad.getBytes(StandardCharsets.UTF_8));
        }
    }

    private static byte[] readAllBytes_mouad(InputStream is_mouad) throws Exception {
        ByteArrayOutputStream buffer_mouad = new ByteArrayOutputStream();
        int nRead_mouad;
        byte[] data_mouad = new byte[16384];
        while ((nRead_mouad = is_mouad.read(data_mouad, 0, data_mouad.length)) != -1) {
            buffer_mouad.write(data_mouad, 0, nRead_mouad);
        }
        return buffer_mouad.toByteArray();
    }

    public static int purge_mouad(Context context_mouad) {
        File[] files_mouad = context_mouad.getCacheDir().listFiles();
        if (files_mouad == null) return 0;
        int deleted_mouad = 0;
        for (File f_mouad : files_mouad) {
            if (f_mouad.delete()) deleted_mouad++;
        }
        return deleted_mouad;
    }
}
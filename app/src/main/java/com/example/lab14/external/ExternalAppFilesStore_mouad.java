package com.example.lab14.external;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public final class ExternalAppFilesStore_mouad {

    private ExternalAppFilesStore_mouad() {}

    public static String write_mouad(Context context_mouad, String fileName_mouad, String content_mouad) throws Exception {
        File dir_mouad = context_mouad.getExternalFilesDir(null);
        if (dir_mouad == null) return null;

        File file_mouad = new File(dir_mouad, fileName_mouad);
        try (FileOutputStream fos_mouad = new FileOutputStream(file_mouad)) {
            fos_mouad.write(content_mouad.getBytes(StandardCharsets.UTF_8));
        }
        return file_mouad.getAbsolutePath();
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

    public static boolean delete_mouad(Context context_mouad, String fileName_mouad) {
        File dir_mouad = context_mouad.getExternalFilesDir(null);
        if (dir_mouad == null) return false;

        File file_mouad = new File(dir_mouad, fileName_mouad);
        return file_mouad.delete();
    }
}
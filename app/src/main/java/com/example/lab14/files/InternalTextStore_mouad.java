package com.example.lab14.files;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public final class InternalTextStore_mouad {

    private InternalTextStore_mouad() {}

    public static void writeUtf8_mouad(Context context_mouad, String fileName_mouad, String content_mouad) throws Exception {
        try (FileOutputStream fos_mouad = context_mouad.openFileOutput(fileName_mouad, Context.MODE_PRIVATE)) {
            fos_mouad.write(content_mouad.getBytes(StandardCharsets.UTF_8));
        }
    }

    public static String readUtf8_mouad(Context context_mouad, String fileName_mouad) throws Exception {
        try (FileInputStream fis_mouad = context_mouad.openFileInput(fileName_mouad)) {
            byte[] bytes_mouad = readAllBytes_mouad(fis_mouad);
            return new String(bytes_mouad, StandardCharsets.UTF_8);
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

    public static boolean delete_mouad(Context context_mouad, String fileName_mouad) {
        return context_mouad.deleteFile(fileName_mouad);
    }
}
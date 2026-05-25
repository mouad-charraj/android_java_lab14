package com.example.lab14.files;

import android.content.Context;
import com.example.lab14.model.Student_mouad;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public final class StudentsJsonStore_mouad {

    public static final String FILE_NAME_mouad = "students_mouad.json";

    private StudentsJsonStore_mouad() {}

    public static void save_mouad(Context context_mouad, List<Student_mouad> students_mouad) throws Exception {
        String json_mouad = toJson_mouad(students_mouad);
        try (var fos_mouad = context_mouad.openFileOutput(FILE_NAME_mouad, Context.MODE_PRIVATE)) {
            fos_mouad.write(json_mouad.getBytes(StandardCharsets.UTF_8));
        }
    }

    public static List<Student_mouad> load_mouad(Context context_mouad) {
        try (FileInputStream fis_mouad = context_mouad.openFileInput(FILE_NAME_mouad)) {
            byte[] bytes_mouad = readAllBytes_mouad(fis_mouad);
            String json_mouad = new String(bytes_mouad, StandardCharsets.UTF_8);
            return fromJson_mouad(json_mouad);
        } catch (Exception e_mouad) {
            return new ArrayList<>();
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

    public static boolean delete_mouad(Context context_mouad) {
        return context_mouad.deleteFile(FILE_NAME_mouad);
    }

    private static String toJson_mouad(List<Student_mouad> students_mouad) throws Exception {
        JSONArray arr_mouad = new JSONArray();
        for (Student_mouad s_mouad : students_mouad) {
            JSONObject obj_mouad = new JSONObject();
            obj_mouad.put("id_mouad", s_mouad.id_mouad);
            obj_mouad.put("name_mouad", s_mouad.name_mouad);
            obj_mouad.put("age_mouad", s_mouad.age_mouad);
            arr_mouad.put(obj_mouad);
        }
        return arr_mouad.toString();
    }

    private static List<Student_mouad> fromJson_mouad(String json_mouad) throws Exception {
        JSONArray arr_mouad = new JSONArray(json_mouad);
        List<Student_mouad> list_mouad = new ArrayList<>();
        for (int i_mouad = 0; i_mouad < arr_mouad.length(); i_mouad++) {
            JSONObject obj_mouad = arr_mouad.getJSONObject(i_mouad);
            list_mouad.add(new Student_mouad(
                obj_mouad.getInt("id_mouad"), 
                obj_mouad.getString("name_mouad"), 
                obj_mouad.getInt("age_mouad")
            ));
        }
        return list_mouad;
    }
}
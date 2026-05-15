package org.example;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class GradesSystem {

    static List<Subject> subjects = new ArrayList<>();

    static String dataPath = System.getProperty("user.home") + "\\AppData\\Roaming\\Gradess\\grades.json";

    public static Subject findSubject(String name){

        for(Subject subject : subjects){
            if(subject.name.equals(name)){
                return subject;
            }
        }
        return null;

    }

    public static void addSubject(String name) {

        if(subjects.size() <= 10){
            if(findSubject(name) == null){
                Subject subject = new Subject(name);
                subjects.add(subject);
            }else{
                System.out.println("The subject already exist in the list.");
            }
        }else{
            System.out.print("The list is full!! You cannot add more subjects.");
        }

    }

    public static void removeSubject(String name){

        if(!subjects.isEmpty()){
            if(findSubject(name) != null){
                subjects.remove(findSubject(name));
                System.out.println("The subject was removed successfully.");
            }else{
                System.out.println("The subject does not exist in the list.");
            }
        }else{
            System.out.println("The list is empty...");
        }

    }

    public static void changeGrade(String name, int newGrade){

        if(!subjects.isEmpty()) {
            Subject subject = findSubject(name);
            if (subject != null) {
                subject.grade = newGrade;
                System.out.println("The grade was modified successfully.");
            } else {
                System.out.println("The subject does not exist in the list.");
            }

        }else{
            System.out.println("The list is empty...");
        }
    }

    public static void saveData() {
        try {
            File file = new File(dataPath);
            file.getParentFile().mkdirs();
            Gson gson = new Gson();
            FileWriter writer = new FileWriter(file);
            writer.write(gson.toJson(subjects));
            writer.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void loadData() {
        try {
            Gson gson = new Gson();
            FileReader reader = new FileReader(dataPath);
            Type type = new TypeToken<List<Subject>>(){}.getType();
            subjects = gson.fromJson(reader, type);
            if(subjects == null) subjects = new ArrayList<>();
        } catch (Exception e) {
            subjects = new ArrayList<>();
        }
    }

    public static double theAverage(){

        double sum = 0;
        if(!subjects.isEmpty()){
            for(Subject subject : subjects){
                sum += subject.grade;
            }
            return sum/subjects.size();
        }

        System.out.println("The list is empty...");
        return -1;

    }

}
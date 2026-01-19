package nivell2.model;

import nivell2.annotation.JsonSerialize;

import java.io.File;
import java.io.FileWriter;
import java.lang.reflect.Field;

public class JsonSerializer {

    public static void serialize(Object object){
        Class<?> objectClass = object.getClass();

        if(objectClass.isAnnotationPresent(JsonSerialize.class)){
            JsonSerialize annotation = objectClass.getAnnotation(JsonSerialize.class);

            String directory = annotation.directory();
            String fileName = "SerializedObjects.json";

            File jsonFile = new File(directory,  fileName);

            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("{");

            Field[] fields = objectClass.getDeclaredFields();

            try{
                for(Field field : fields){
                    field.setAccessible(true);
                    String key = field.getName();
                    Object value = field.get(object);

                    stringBuilder.append("\"").append(key).append("\": \"").append(value).append("\",");
                }

                if(fields.length > 0){
                    stringBuilder.deleteCharAt(stringBuilder.length()-1);
                }
                stringBuilder.append("}");
                stringBuilder.append(System.lineSeparator());

                try(FileWriter fileWriter = new FileWriter(jsonFile, true)){
                    fileWriter.write(stringBuilder.toString());
                    System.out.println("Object added in JsonFile!");
                }
            } catch(Exception e){
                e.printStackTrace();
            }
        } else{
            System.out.println("The object is not annotated with @JsonSerialize.");
        }
    }
}

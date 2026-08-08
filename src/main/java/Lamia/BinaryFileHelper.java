package Lamia;

import java.io.*;
import java.util.ArrayList;

public class BinaryFileHelper {
    public static <T> void write(String fileName, ArrayList<T> list) {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName));
            oos.writeObject(list);
            oos.close();
        }
        catch (IOException e) {
            e.printStackTrace();
        }

    }

    @SuppressWarnings("unchecked")

    public static <T> ArrayList<T> read(String fileName) {

        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName));
            ArrayList<T> list = (ArrayList<T>) ois.readObject();
            ois.close();
            return list;
        }
        catch (IOException | ClassNotFoundException e) {
            return new ArrayList<>();

        }

    }

}

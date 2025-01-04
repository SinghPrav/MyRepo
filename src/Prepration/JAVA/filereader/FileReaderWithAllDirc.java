package Prepration.JAVA.filereader;

import java.io.File;
import java.util.Stack;

public class FileReaderWithAllDirc {
    public static void main(String[] args) {
        //filesFromFolderRecurr();
        filesStack();
    }

    private static void filesStack() {
        String mainDir = "/Users/prasingh65/Downloads/Couchbase-db-json";
        File file = new File(mainDir);
        Stack<File> s = new Stack<>();
        s.push(file);
        System.out.println("Content of Directory " + mainDir
                + " is");
        while (!s.empty()) {
            File tmpF = s.pop();
            if (tmpF.isFile()) {
                System.out.println(tmpF.getName());
            } else if (tmpF.isDirectory()) {
                File[] f = tmpF.listFiles();
                for (File fpp : f) {
                    s.push(fpp);
                }
            }
        }
    }

    private static void filesFromFolderRecurr() {
        String maindirpath = "/Users/prasingh65/Downloads/Couchbase-db-json";
        File maindir = new File(maindirpath);
        if (maindir.exists() && maindir.isDirectory()) {
            // array for files and sub-directories
            // of directory pointed by maindir
            File arr[] = maindir.listFiles();

            System.out.println(
                    "**********************************************");
            System.out.println(
                    "Files from main directory : " + maindir);
            System.out.println(
                    "**********************************************");

            // Calling recursive method
            recursivePrint(arr, 0);
        }
    }

    static void recursivePrint(File[] arr, int level) {
        // for-each loop for main directory files
        for (File f : arr) {
            // tabs for internal levels
            for (int i = 0; i < level; i++)
                System.out.print("\t");

            if (f.isFile())
                System.out.println(f.getName());

            else if (f.isDirectory()) {
                System.out.println("[" + f.getName() + "]");

                // recursion for sub-directories
                recursivePrint(f.listFiles(), level + 1);
            }
        }
    }
}

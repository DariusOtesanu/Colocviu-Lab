import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;
import java.io.FileWriter;
import java.io.FileNotFoundException;
import java.util.List;
import java.io.File;

public class Main {

    public static void WriteToFile(List<ListaJudete> judeteList,
                                   String fileOutput) {

        try (PrintWriter pw = new PrintWriter(new FileWriter(fileOutput))) {

            for (ListaJudete j : judeteList) {
                pw.println(j);
            }

            pw.println(); // rand gol pentru separatie

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {

        List<ListaJudete> judeteList = new ArrayList<>();

        String filePath =
                "C:\\Users\\otesa\\IdeaProjects\\ColocviuLaborator\\src\\judete.txt";

        String fileOutput =
                "C:\\Users\\otesa\\IdeaProjects\\ColocviuLaborator\\src\\output.txt";

        try (Scanner sc = new Scanner(new File(filePath))) {

            while (sc.hasNextLine()) {

                String line = sc.nextLine();
                String[] data = line.split(" ");

                String cod = data[0];
                String name = data[1];
                String region = data[2];
                int nrLoc = Integer.parseInt(data[3]);
                int suprafata = Integer.parseInt(data[4]);

                judeteList.add(
                        new ListaJudete(
                                cod,
                                name,
                                region,
                                suprafata,
                                nrLoc
                        )
                );
            }

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        judeteList.sort(
                Comparator.comparingDouble(
                        ListaJudete::getDensitate
                ).reversed()
        );

        WriteToFile(judeteList, fileOutput);
    }
}
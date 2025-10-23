public class Hafizh2_18 {
    public static void main(String[] args) {
        String[] MataPelajaran = new String[6];
        MataPelajaran[0] = "Matematika";
        MataPelajaran[1] = "Bahasa Indonesia";
        MataPelajaran[2] = "Bahasa Inggris";
        MataPelajaran[3] = "RPL";
        MataPelajaran[4] = "PKN";
        MataPelajaran[5] = "Olahraga";
        
        System.out.println("List Mata Pelajaran:");
        for (int i = 0; i+1 < MataPelajaran.length; i++) {
            System.out.println(MataPelajaran[i]);
        }
    }
}

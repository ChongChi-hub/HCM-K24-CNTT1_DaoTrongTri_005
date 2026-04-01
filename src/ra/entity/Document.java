package ra.entity;

import java.util.Scanner;

public class Document {
    private String documentID;
    private String documentName;
    private double fileSize;
    private int downloads;

    public Document() {
    }

    public Document(String documentID, String documentName, double fileSize, int downloads) {
        this.documentID = documentID;
        this.documentName = documentName;
        this.fileSize = fileSize;
        this.downloads = downloads;
    }

    public String getDocumentID() {
        return documentID;
    }

    public void setDocumentID(String documentID) {
        this.documentID = documentID;
    }

    public String getDocumentName() {
        return documentName;
    }

    public void setDocumentName(String documentName) {
        this.documentName = documentName;
    }

    public double getFileSize() {
        return fileSize;
    }

    public void setFileSize(double fileSize) {
        this.fileSize = fileSize;
    }

    public int getDownloads() {
        return downloads;
    }

    public void setDownloads(int downloads) {
        this.downloads = downloads;
    }

    public void inputData(Scanner scanner){
        while (true) {
            System.out.print("Nhap ma tai lieu: ");
            this.documentID = scanner.nextLine().trim();
            if (!this.documentID.isEmpty()) break;
            System.err.println("Ma lieu khong duoc de trong");

        }

        while (true) {
            System.out.print("Nhap ten tai lieu: ");
            this.documentName = scanner.nextLine().trim();
            if (!documentName.isEmpty()) break;
            System.err.println("Ten tai lieu khogn duoc de trong");

        }

        while (true) {
            try {
                System.out.print("Nhap dung luong file: ");
                this.fileSize = Double.parseDouble(scanner.nextLine().trim());
                if (this.fileSize > 0) break;
                System.err.println("Dung luong file phai > 0");
            } catch (NumberFormatException e) {
                System.err.println("Vui long nhap dinh dang so hop le");
            }
        }

        while (true) {
            try {
                System.out.print("Nhap so luot tai xuong: ");
                this.downloads = Integer.parseInt(scanner.nextLine().trim());
                if (this.downloads >= 0) break;
                System.err.println("Luot tai xuong phai lon honbhoac bang 0");

            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap dinh dang so nguyen hop le");
            }
        }
    }
    public void displayData(){
        System.out.printf("|%-15s|%-30s|%-15.2f|%-15d|\n", documentID, documentName, fileSize, downloads);
    }
}

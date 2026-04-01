package ra.presentation;

import ra.business.DocumentBusiness;
import ra.entity.Document;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class DocumentManagement {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        DocumentBusiness bussiness = DocumentBusiness.getInstance();

        while (true){
            System.out.println("\n-------------------- Document Management --------------------");
            System.out.println("1. Hien thi danh sach toan bo tai lieu.");
            System.out.println("2. Them moi tai lieu.");
            System.out.println("3. Cap nhat thong tin tai lieu theo ma tai lieu.");
            System.out.println("4. Xoa tai lieu theo ma tai lieu.");
            System.out.println("5. Tim kiem tai lieu theo ten.");
            System.out.println("6. Loc danh sach tai lieu pho bien (Luot tai >= 1000).");
            System.out.println("7. Sap xep danh sach tai lieu giam dan theo luot tai.");
            System.out.println("8. Thoat.");
            System.out.print("Lua chon cua ban: ");

            int choice = -1;

            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e){
                System.out.println("Vui long nhap so tu 1 - 8");
                continue;
            }

            switch (choice){
                case 1:
                    bussiness.displayAll();
                    break;

                case 2:
                    addNewDocument(scanner, bussiness);
                    break;

                case 3:
                    updateDocument(scanner, bussiness);
                    break;

                case 4:
                    deleteDocument(scanner, bussiness);
                    break;

                case 5:
                    searchDocument(scanner, bussiness);
                    break;

                case 6:
                    filterPopular(bussiness);
                    break;

                case 7:
                    sortDocuments(bussiness);
                    break;

                case 8:
                    System.out.println("Thoat chuong trinh");
                    scanner.close();
                    break;
            }
        }
    }

//    them moi lien tuc
    private static void addNewDocument(Scanner scanner, DocumentBusiness business){
        boolean isContinue = true;
        while (isContinue){
            System.out.println("\n-----Them moi tai lieu-----");
            Document doc = new Document();
            boolean isAdded = false;

            while (!isAdded){
                doc.inputData(scanner);
                isAdded = business.addDocument(doc);
                if (!isAdded){
                    System.err.println("Ma tai lieu da ton tai, nhap lai thong tin cho tai lieu nay");
                }
            }
            System.out.println("Them tai lieu thanh cong");
            System.out.print("Ban co muon them tiep khong (Y/N): ");
            String ans = scanner.nextLine().trim();

            if (ans.equalsIgnoreCase("N")){
                isContinue = false;
            } else if (ans.equalsIgnoreCase("Y")) {
                isContinue = true;
            } else {
                break;
            }
        }
    }
//    xu ly cap nhat
    private static void updateDocument(Scanner scanner, DocumentBusiness business){
        System.out.print("Nhap ma tai lieu can cap nhat: ");
        String updateId = scanner.nextLine().trim();
        Optional<Document> optDoc = business.getDocumentById(updateId);
        if (optDoc.isPresent()){
            Document doc = optDoc.get();
            System.out.println("Tai lieu hien tai: ");
            doc.displayData();

            boolean isUpdating = true;
            while (isUpdating){
                System.out.println("\nChon thong tin muon cap nhat: ");
                System.out.println("1. Cap nhat ten.");
                System.out.println("2. Cap nhat dung luong.");
                System.out.println("3. Cap nhat luot tai.");
                System.out.println("4. Hoan tat.");

                try {
                    int updateChoice = Integer.parseInt(scanner.nextLine().trim());
                    switch (updateChoice){
                        case 1:
                            System.out.print("Nhap ten tai lieu moi: ");
                            String newName = scanner.nextLine().trim();
                            if (!newName.isEmpty()){
                                doc.setDocumentName(newName);
                                System.out.println("Cap nhat thanh cong");
                            } else {
                                System.out.println("Ten khogn duoc de torng");
                            }
                            break;

                        case 2:
                            System.out.print("Nhap dung luong moi: ");
                            double newSize = Double.parseDouble(scanner.nextLine().trim());
                            if (newSize > 0){
                                doc.setFileSize(newSize);
                                System.out.println("Cap nhat thanh cong");
                            } else {
                                System.out.println("Dung luong phai > 0");
                            }
                            break;

                        case 3:
                            System.out.print("Nhap luot tai moi: ");
                            int newDownloads = Integer.parseInt(scanner.nextLine().trim());
                            if (newDownloads >= 0){
                                doc.setDownloads(newDownloads);
                                System.out.println("Cap nhat thanh cong");
                            } else {
                                System.out.println("Luot tai phai >= 0");
                            }
                            break;

                        case 4:
                            isUpdating = false;
                            break;

                        default:
                            System.out.println("Lua chon khong hop le");
                    }
                } catch (NumberFormatException e){
                    System.out.println("VUi long nhap so hop le");
                }
            }
        } else {
            System.out.println("Ma tai lieu khong ton tai trong he thong");
        }
    }

//    xu ly xoa
    private static void deleteDocument(Scanner scanner, DocumentBusiness business){
        System.out.print("Nhap ma tai lieu can xoa: ");
        String deleteId = scanner.nextLine().trim();
        if (business.deleteDocument(deleteId)){
            System.out.println("Xoa thanh cong");
        } else {
            System.out.println("Ma tai lieu khong ton tai");
        }
    }

//    xu ly tim kiem
    private static void searchDocument(Scanner scanner, DocumentBusiness business){
        System.out.print("Nhap ten tai lieu can tim: ");
        String keyword = scanner.nextLine().trim();
        List<Document> searchResults = business.searchByName(keyword);

        if (searchResults.isEmpty()){
            System.out.println("Khong tim thay tai lieu");
        } else {
            System.out.println("Tim thay " + searchResults.size() + " tai lieu");
            searchResults.forEach(Document::displayData);
        }
    }

//    loc pho bien
    private static void filterPopular(DocumentBusiness business){
        List<Document> popularDocs = business.filterPopularDocuments();
        if (popularDocs.isEmpty()){
            System.out.println("Khong co tai lieu nao co luot tai >= 1000");
        } else {
            System.out.println("Danh sach tai lieu pho bien: ");
            popularDocs.forEach(Document::displayData);
        }
    }

//    sap xep
    private static void sortDocuments(DocumentBusiness business){
        List<Document> sortedDocs = business.sortDownloadDesc();
        if (sortedDocs.isEmpty()){
            System.out.println("Danh asch tai lieu trong");
        } else {
            System.out.println("Danh sach tai lieu sau khi sap xep giam dan theo luot tai");
            sortedDocs.forEach(Document::displayData);
        }
    }
}

package ra.business;

import ra.entity.Document;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class DocumentBusiness {
    private static DocumentBusiness instance;
    private List<Document> documentList;

    private DocumentBusiness(){
        documentList = new ArrayList<>();
    }

    public static DocumentBusiness getInstance(){
        if (instance == null){
            instance = new DocumentBusiness();
        }
        return  instance;
    }

//    hine thi danh sach
    public void displayAll(){
        if (documentList.isEmpty()){
            System.out.println("Danh sach hien dang trong");
            return;
        }
        System.out.printf("|%-15s|%-30s|%-15s|%-15s|\n", "Ma tai lieu", "Ten tai lieu", "Dung luong", "Luot tai");
        documentList.forEach(Document::displayData);

    }

//    them moi
    public boolean addDocument(Document document){
        boolean isExist = documentList.stream().anyMatch(d -> d.getDocumentID().equals(document.getDocumentID()));
        if (isExist){
            return false; // trung id
        }
        documentList.add(document);
        return true;
    }

//    lay tai lieu theo id tra ve optionla
    public Optional<Document> getDocumentById(String id){
        return documentList.stream().filter(d -> d.getDocumentID().equals(id)).findFirst();
    }

//    xoa
    public boolean deleteDocument(String id){
        return documentList.removeIf(d -> d.getDocumentID().equals(id));
    }

//    tim kiem theo ten
    public List<Document> searchByName (String name){
        return documentList.stream().filter(d -> d.getDocumentName().toLowerCase().contains(name.toLowerCase())).collect(Collectors.toList());
    }

//    Loc danh sach pho bien doc co downlaod >= 1000
    public List<Document> filterPopularDocuments(){
        return documentList.stream().filter(d -> d.getDownloads() >= 1000).collect(Collectors.toList());
    }

//    sap xep giam dan theo dowload
    public List<Document> sortDownloadDesc(){
        return documentList.stream().sorted(Comparator.comparingInt(Document::getDownloads).reversed()).collect(Collectors.toList());
    }
}

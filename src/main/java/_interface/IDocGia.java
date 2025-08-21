package _interface;

import model.DocGiaModel;
import java.util.List;

public interface IDocGia {
    List<DocGiaModel> getAllDocGia();
    boolean addDocGia(DocGiaModel dg);
    boolean updateDocGia(DocGiaModel dg);
    boolean deleteDocGia(String maDocGia);
    List<DocGiaModel> searchDocGia(String keyword);
}

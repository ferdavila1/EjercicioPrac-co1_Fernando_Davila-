
package EjercicioPrac_co1_Fernando_Davila.service;

import EjercicioPrac_co1_Fernando_Davila.domain;
import java.util.List;

public interface CategoriaService {
    List<Book> findAll();
    Book findById(Long id);
    Book save(Book book);
    void deleteById(Long id);
}




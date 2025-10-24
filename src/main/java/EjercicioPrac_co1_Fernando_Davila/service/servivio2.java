/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package EjercicioPrac_co1_Fernando_Davila.service;


import EjercicioPrac_co1_Fernando_Davila.domain;
import EjercicioPrac_co1_Fernando_Davila.repository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class servivio2 implements CategoriaService {
    private final Repository repo;
    public servivio2(Repository repo) { this.repo = repo; }

    @Override
    public List<Book> findAll() { return repo.findAll(); }

    @Override
    public Book findById(Long id) { return repo.findById(id).orElse(null); }

    @Override
    public Book save(Book book) { return repo.save(book); }

    @Override
    public void deleteById(Long id) { repo.deleteById(id); }
}

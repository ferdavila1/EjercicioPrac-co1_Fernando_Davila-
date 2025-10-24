/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package EjercicioPrac_co1_Fernando_Davila.repository;


import com.tuempresa.biblioteca.domain.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Repository extends JpaRepository<Book, Long> {
}



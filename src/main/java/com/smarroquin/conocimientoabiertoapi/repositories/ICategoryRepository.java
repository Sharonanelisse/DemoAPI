package com.smarroquin.conocimientoabiertoapi.repositories;

import com.smarroquin.conocimientoabiertoapi.models.Category;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ICategoryRepository extends JpaRepository<Category, Long> {

}

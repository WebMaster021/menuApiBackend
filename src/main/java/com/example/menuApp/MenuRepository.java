package com.example.menuApp;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
interface MenuRepository extends JpaRepository<MenuItem, Long> {

}

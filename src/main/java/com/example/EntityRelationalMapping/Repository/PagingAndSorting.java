package com.example.EntityRelationalMapping.Repository;

import com.example.EntityRelationalMapping.Models.User;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface PagingAndSorting extends PagingAndSortingRepository<User,Integer> {

}

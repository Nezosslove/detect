package com.gdctjt.core.repository;

import java.io.Serializable;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.data.repository.PagingAndSortingRepository;

/**
 * baseRepository
 * @author chenguang
 * @date 2019-06-23 11:12:48
 */
@NoRepositoryBean
public interface IBaseRepository<T, ID extends Serializable> extends JpaRepository<T, ID>,PagingAndSortingRepository<T, ID>, JpaSpecificationExecutor<T>
{

}


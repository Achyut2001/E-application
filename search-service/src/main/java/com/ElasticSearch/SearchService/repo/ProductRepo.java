package com.ElasticSearch.SearchService.repo;

import com.ElasticSearch.SearchService.entity.Product;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepo extends ElasticsearchRepository<Product,Integer> {


 }

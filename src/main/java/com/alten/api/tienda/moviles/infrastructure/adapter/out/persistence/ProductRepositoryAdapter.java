package com.alten.api.tienda.moviles.infrastructure.adapter.out.persistence;

import com.alten.api.tienda.moviles.application.port.out.ProductRepositoryPort;
import com.alten.api.tienda.moviles.domain.model.Product;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;

@Component
public class ProductRepositoryAdapter implements ProductRepositoryPort {

    private final SpringDataProductRepository repository;
    private final ProductMapper mapper;
    private final MongoTemplate mongoTemplate;

    public ProductRepositoryAdapter(
            SpringDataProductRepository repository,
            ProductMapper mapper,
            MongoTemplate mongoTemplate) {
        this.repository = repository;
        this.mapper = mapper;
        this.mongoTemplate = mongoTemplate;
    }

    @Override
    public List<Product> findProducts(
            String search,
            Integer limit,
            Integer offset) {

        int pageSize = limit == null ? 10 : Math.min(500, Math.max(1, limit));
        int start = offset == null ? 0 : Math.max(0, offset);

        Query query = new Query()
                .with(Sort.by(Sort.Direction.ASC, "id"))
                .skip(start)
                .limit(pageSize);

        if (search != null && !search.isBlank()) {
            String[] searchTerms = search.trim().split("\\s+");

            Criteria[] termCriteria = java.util.Arrays.stream(searchTerms)
                    .map(term -> {
                        String searchPattern = Pattern.quote(term);

                        return new Criteria().orOperator(
                                Criteria.where("brand").regex(searchPattern, "i"),
                                Criteria.where("name").regex(searchPattern, "i")
                        );
                    })
                    .toArray(Criteria[]::new);

            query.addCriteria(new Criteria().andOperator(termCriteria));
        }

        return this.mongoTemplate.find(query, ProductDocument.class)
                .stream()
                .map(this.mapper::toDomain)
                .toList();
    }

    @Override
    public Optional<Product> findProductById(String id) {
        return this.repository.findById(id)
                .map(this.mapper::toDomain);
    }

    @Override
    public List<Product> findProductsByIds(List<String> ids) {
        return this.repository.findAllById(ids).stream()
                .map(this.mapper::toDomain)
                .toList();
    }
}

package ua.duikt.northwind.repository;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Root;
import org.hibernate.Session;
import org.hibernate.Transaction;
import ua.duikt.northwind.dto.LateOrderEmployeeDto;
import ua.duikt.northwind.dto.ProductOrderTotalDto;
import ua.duikt.northwind.dto.SupplierPriceRangeDto;
import ua.duikt.northwind.entity.Category;
import ua.duikt.northwind.entity.Product;
import ua.duikt.northwind.entity.Supplier;
import ua.duikt.northwind.util.HibernateUtil;

import java.util.List;

public class NorthwindOrmRepository {

    public List<SupplierPriceRangeDto> getSupplierMinMaxPrices() {
        String hql = "SELECT new ua.duikt.northwind.dto.SupplierPriceRangeDto(" +
                     "s.supplierId, s.companyName, MIN(p.unitPrice), MAX(p.unitPrice)) " +
                     "FROM Product p JOIN p.supplier s " +
                     "GROUP BY s.supplierId, s.companyName " +
                     "ORDER BY s.supplierId";
        try (Session session = HibernateUtil.openSession()) {
            return session.createQuery(hql, SupplierPriceRangeDto.class).getResultList();
        }
    }

    public List<LateOrderEmployeeDto> getLateShippedOrdersWithEmployees() {
        String hql = "SELECT new ua.duikt.northwind.dto.LateOrderEmployeeDto(" +
                     "o.orderId, e.firstName, e.lastName) " +
                     "FROM Order o JOIN o.employee e " +
                     "WHERE o.shippedDate > o.requiredDate " +
                     "ORDER BY o.orderId";
        try (Session session = HibernateUtil.openSession()) {
            return session.createQuery(hql, LateOrderEmployeeDto.class).getResultList();
        }
    }

    public List<ProductOrderTotalDto> getProductsWithTotalOrderedBelow(long threshold) {
        String hql = "SELECT new ua.duikt.northwind.dto.ProductOrderTotalDto(" +
                     "p.productId, p.productName, SUM(od.quantity)) " +
                     "FROM OrderDetail od JOIN od.product p " +
                     "GROUP BY p.productId, p.productName " +
                     "HAVING SUM(od.quantity) < :threshold " +
                     "ORDER BY p.productId";
        try (Session session = HibernateUtil.openSession()) {
            return session.createQuery(hql, ProductOrderTotalDto.class)
                    .setParameter("threshold", threshold)
                    .getResultList();
        }
    }

    public List<String> getProductNamesByCategory(String categoryName) {
        try (Session session = HibernateUtil.openSession()) {
            CriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery<String> cq = cb.createQuery(String.class);
            Root<Product> product = cq.from(Product.class);
            Join<Product, Category> category = product.join("category");

            cq.select(product.get("productName"))
              .where(cb.equal(category.get("categoryName"), categoryName))
              .orderBy(cb.asc(product.get("productName")));

            return session.createQuery(cq).getResultList();
        }
    }

    public List<Category> getAllCategories() {
        try (Session session = HibernateUtil.openSession()) {
            return session.createQuery("FROM Category ORDER BY categoryId", Category.class).getResultList();
        }
    }

    public List<Supplier> getAllSuppliers() {
        try (Session session = HibernateUtil.openSession()) {
            return session.createQuery("FROM Supplier ORDER BY supplierId", Supplier.class).getResultList();
        }
    }

    public List<Product> getProducts(int limit) {
        try (Session session = HibernateUtil.openSession()) {
            return session.createQuery(
                    "SELECT p FROM Product p LEFT JOIN FETCH p.category LEFT JOIN FETCH p.supplier ORDER BY p.productId",
                    Product.class)
                    .setMaxResults(limit)
                    .getResultList();
        }
    }

    public Product getProductById(int productId) {
        try (Session session = HibernateUtil.openSession()) {
            return session.get(Product.class, productId);
        }
    }

    public boolean updateProductNotes(int productId, String notes) {
        Transaction tx = null;
        try (Session session = HibernateUtil.openSession()) {
            tx = session.beginTransaction();
            Product product = session.get(Product.class, productId);
            if (product == null) {
                tx.rollback();
                return false;
            }
            product.setNotes(notes);
            session.merge(product);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            throw e;
        }
    }
}

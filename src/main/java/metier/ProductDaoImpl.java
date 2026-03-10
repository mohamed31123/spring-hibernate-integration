package metier;


import dao.IDao;
import entities.Product;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;


import java.util.List;

@Repository
public class ProductDaoImpl implements IDao<Product> {

    @Autowired
    SessionFactory sessionFactory;

    @Override
    @Transactional
    public boolean create(Product o) {
       Session session = sessionFactory.getCurrentSession();
       session.save(o);
        return true;
    }

    @Override
    public boolean delete(Product o) {
        Session session = sessionFactory.getCurrentSession();
        session.delete(o);
        return true;
    }

    @Override
    public boolean update(Product o) {
        Session session = sessionFactory.getCurrentSession();
        session.saveOrUpdate(o);
        return true;
    }

    @Override
    public Product getById(int id) {
        Session session = sessionFactory.getCurrentSession();
        return session.get(Product.class, id);

    }

    @Override
    public List<Product> getAll() {
        Session session = sessionFactory.getCurrentSession();
        return session.createQuery("from Product").list();
    }
}

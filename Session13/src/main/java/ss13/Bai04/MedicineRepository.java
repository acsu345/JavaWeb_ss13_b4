package ss13.Bai04;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import ss13.Bai02.model.Medicine;

import java.time.LocalDate;
import java.util.List;

public class MedicineRepository {

    private final SessionFactory sessionFactory;

    public MedicineRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public List<Medicine> findExpiredMedicines() {
        Session session = sessionFactory.getCurrentSession();

        String hql = "FROM Medicine m WHERE m.expiryDate < :today";

        Query<Medicine> query = session.createQuery(hql, Medicine.class);
        query.setParameter("today", LocalDate.now());

        return query.getResultList();
    }
}
package com.healthcare.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.healthcare.entity.User;

@Repository
public class UserDaoImpl implements UserDao{
	@Autowired
	private SessionFactory sessionFactory;
	
	public Session getSession() {
		return sessionFactory.getCurrentSession();
	}

	@Override
	public void save(User user) {
		// TODO Auto-generated method stub
		getSession().persist(user);
	}

	@Override
	public void update(User user) {
		// TODO Auto-generated method stub
		getSession().merge(user);
	}

	@Override
	public void delete(int id) {
		// TODO Auto-generated method stub
		User user=getbyId(id);
		if(user!=null) getSession().remove(user);
	}

	@Override
	public User getbyId(int id) {
		// TODO Auto-generated method stub
		return getSession().find(User.class, id);
	}

	@Override
	public List<User> getAll() {
		// TODO Auto-generated method stub
		return getSession().createQuery("From User",User.class).list();
	}

	@Override
	public User getUserByUsername(String username) {
		// TODO Auto-generated method stub
		String hql = "from User where username = :username";
        return getSession().createQuery(hql, User.class)
                .setParameter("username", username)
                .uniqueResult();
	}
}

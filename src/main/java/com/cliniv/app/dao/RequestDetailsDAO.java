package com.cliniv.app.dao;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Repository;
import com.cliniv.app.entity.RequestDetailsEntity;

@Repository
public class RequestDetailsDAO extends ClinIVDAO<RequestDetailsEntity> {

	private static final Log log = LogFactory.getLog(RequestDetailsDAO.class);

	public RequestDetailsEntity findBySessionId(String sessionId) {
		RequestDetailsEntity instance = new RequestDetailsEntity();
		try {
			instance = entityManager.createQuery("select d from RequestDetailsEntity d where d.sessionId = :sessionId ",
					RequestDetailsEntity.class).setParameter("sessionId", sessionId).getSingleResult();
			log.info("get successful");
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
		}
		return instance;

	}
	
	public List<RequestDetailsEntity> findAll(String username) {
		List<RequestDetailsEntity> instance = new ArrayList<RequestDetailsEntity>();
		try {
			System.out.print("Data" + instance.size());
			instance = entityManager.createQuery("select d from RequestDetailsEntity d where d.username = :username",
					RequestDetailsEntity.class).setParameter("username", username).getResultList();
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
		}
		return instance;
	}
}

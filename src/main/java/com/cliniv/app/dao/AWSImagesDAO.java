package com.cliniv.app.dao;
// Generated Aug 2, 2015 5:41:10 PM by Hibernate Tools 3.4.0.CR1


import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Repository;

import com.cliniv.app.entity.AWSImagesEntity;

/**
 * Home object for domain model class TDisplayPicture.
 * @see com.cliniv.app.dao.AWSImagesDAO
 * @author Hibernate Tools
 */
@Repository
public class AWSImagesDAO extends ClinIVDAO<AWSImagesEntity>{

	private static final Log log = LogFactory.getLog(AWSImagesDAO.class);
public AWSImagesEntity findDPImage(Integer id) {
	log.info("Getting Entity Instance with ID: " + id);
	AWSImagesEntity instance = null;
	try {
		instance = entityManager.createQuery("select d from DisplayPictureEntity d where d.dpId = :dpId ",AWSImagesEntity.class).setParameter("dpId", id).getSingleResult();
		log.info("get successful");
		return instance;
	} catch (RuntimeException re) {
		log.error("get failed", re);
	}
	return instance;	
	
}
}

package controllers;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import models.Gatos;

public class GatoControllers {

public String createGato(String nombre, String raza, String color) {
		
		SessionFactory sessionFactory = new 
		Configuration().configure("Hibernate.cfg.xml").addAnnotatedClass(Gatos.class).buildSessionFactory();
		
		Session session = sessionFactory.openSession();
		
		try {
		
			Gatos gato = new Gatos(nombre, raza, color);
			
			session.beginTransaction();
			
			session.persist(gato);
			
			session.getTransaction().commit();
			
			sessionFactory.close();
			
			return "Gato Creado";
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "Error al registrar Gato";
	}
	
	public String deleteGato(int id) {
		SessionFactory sessionFactory = new 
				Configuration().configure("Hibernate.cfg.xml").addAnnotatedClass(Gatos.class).buildSessionFactory();
				
				Session session = sessionFactory.openSession();
				
				try {
					
					session.beginTransaction();
					
					Gatos gato = session.find(Gatos.class, id);
					
					session.remove(gato);
					
					session.getTransaction().commit();
					
					sessionFactory.close();
					
					return "Gato Eliminado Correctamente";
					
				} catch (Exception e) {
					e.printStackTrace();
				}
				return "Error al Eliminar Gato";
	}
	public String updateGato(int id, String nombre) {
	
	SessionFactory sessionFactory = new 
			Configuration().configure("Hibernate.cfg.xml").addAnnotatedClass(Gatos.class).buildSessionFactory();
			
			Session session = sessionFactory.openSession();
			
			try {
				
				session.beginTransaction();
				
				Gatos gato = session.find(Gatos.class, id);
				
				gato.setNombre(nombre);
				
				session.merge(gato);
				
				session.getTransaction().commit();
				
				sessionFactory.close();
				
				return "Gato Actualizado Correctamente";
				
			} catch (Exception e) {
				e.printStackTrace();
			}
			return "Error al Actualizar Gato";
	
		}
	
	public String getGato(int id) {
		
		SessionFactory sessionFactory = new 
				Configuration().configure("Hibernate.cfg.xml").addAnnotatedClass(Gatos.class).buildSessionFactory();
				
				Session session = sessionFactory.openSession();
				
				try {
					
					session.beginTransaction();
					
					Gatos gato = session.find(Gatos.class, id);
					
					
					session.getTransaction().commit();
					
					sessionFactory.close();
					
					return gato.toString();
					
					
				} catch (Exception e) {
					e.printStackTrace();
				}
				return "Error gato no Existente";
		
			}
}

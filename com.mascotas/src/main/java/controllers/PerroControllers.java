package controllers;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;


import models.Perros;

public class PerroControllers {

public String createPerro(String nombre, String raza, String color) {
		
		SessionFactory sessionFactory = new 
		Configuration().configure("Hibernate.cfg.xml").addAnnotatedClass(Perros.class).buildSessionFactory();
		
		Session session = sessionFactory.openSession();
		
		try {
		
			Perros perro = new Perros(nombre, raza, color);
			
			session.beginTransaction();
			
			session.persist(perro);
			
			session.getTransaction().commit();
			
			sessionFactory.close();
			
			return "Perro Creado";
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "Error al registrar Perro";
	}
	
	public String deletePerro(int id) {
		SessionFactory sessionFactory = new 
				Configuration().configure("Hibernate.cfg.xml").addAnnotatedClass(Perros.class).buildSessionFactory();
				
				Session session = sessionFactory.openSession();
				
				try {
					
					session.beginTransaction();
					
					Perros perro = session.find(Perros.class, id);
					
					session.remove(perro);
					
					session.getTransaction().commit();
					
					sessionFactory.close();
					
					return "Perro Eliminado Correctamente";
					
				} catch (Exception e) {
					e.printStackTrace();
				}
				return "Error al Eliminar Perro";
	}
	public String updatePerro(int id, String nombre) {
	
	SessionFactory sessionFactory = new 
			Configuration().configure("Hibernate.cfg.xml").addAnnotatedClass(Perros.class).buildSessionFactory();
			
			Session session = sessionFactory.openSession();
			
			try {
				
				session.beginTransaction();
				
				Perros perro = session.find(Perros.class, id);
				
				perro.setNombre(nombre);
				
				session.merge(perro);
				
				session.getTransaction().commit();
				
				sessionFactory.close();
				
				return "Perro Actualizado Correctamente";
				
			} catch (Exception e) {
				e.printStackTrace();
			}
			return "Error al Actualizar Perro";
	
		}
	
	public String getPerro(int id) {
		
		SessionFactory sessionFactory = new 
				Configuration().configure("Hibernate.cfg.xml").addAnnotatedClass(Perros.class).buildSessionFactory();
				
				Session session = sessionFactory.openSession();
				
				try {
					
					session.beginTransaction();
					
					Perros perro = session.find(Perros.class, id);
					
					
					session.getTransaction().commit();
					
					sessionFactory.close();
					
					return perro.toString();
					
					
				} catch (Exception e) {
					e.printStackTrace();
				}
				return "Error Perro no Existente";
		
			}

}

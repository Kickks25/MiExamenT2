package com.jpa.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import com.jpa.interfaces.IProducto;
import com.jpa.modelo.TblProducto;

public class ClassCrudProductoImp  implements IProducto{

	public void registrarProducto(TblProducto tblproducto) {
		//establecemos conexion con la unidad de persistencia
		EntityManagerFactory  conex=Persistence.createEntityManagerFactory("LPII_T2_Cacñahuaraykevin");
	//menejador de entidades segun unidad de persistencia....
		EntityManager em=conex.createEntityManager();
		//************realizamos el proceso.....
		    //iniciar la transaccion...
		em.getTransaction().begin();
		    //registramos datos...
		     //si fuera JDBC seria insert into tbl_producto values......
		em.persist(tblproducto);
		//confirmamos
		em.getTransaction().commit();
		//cerramos
		em.close();
	
	
	} //fin del metodo registrar....

	@Override
/*	public void actualizarEmpleado(TblProducto tblempleado) {
		//establecemos conexion con la unidad de persistencia
				EntityManagerFactory  conex=Persistence.createEntityManagerFactory("ProyectoMavenJpa2025");
			//menejador de entidades segun unidad de persistencia....
				EntityManager em=conex.createEntityManager();
				//************realizamos el proceso.....
				    //iniciar la transaccion...
				em.getTransaction().begin();
				    //Actualizar datos...
				     //si fuera JDBC seria insert into tbl_empleado values......
				em.merge(tblempleado);
				//confirmamos
				em.getTransaction().commit();
				//cerramos
				em.close();
			
			
	} //fin del metodo actualizar...*/

	
	/*public void eliminarProducto(TblProducto tblproducto) {
		// TODO Auto-generated method stub
		
	} //fin del metodo eliminar....*/

	
	public List<TblProducto> listadoProducto() {
		//establecemos conexion con la unidad de persistencia...
		EntityManagerFactory conex=Persistence.createEntityManagerFactory("LPII_T2_Cacñahuaraykevin");
		//manejador de entidades...
		EntityManager em=conex.createEntityManager();
		//realizamos el proceso...
		    //iniciar la transaccion....
		em.getTransaction().begin();
		//aplicamos JPQL  se base en entidades....
		List<TblProducto> listado=em.createQuery("select e from Tblproducto e",TblProducto.class).getResultList();
		//confirmamos...
		em.getTransaction().commit();
		//cerramos
		em.close();
		//retornamos el listado...
		return listado;
	
	} //fin del metodo listar.....

	
	/*public TblProducto buscarEmpleado(TblProducto tblempleado) {
		// TODO Auto-generated method stub
		return null;
	} //fin del metodo buscar.....*/

	


	@Override
	public void eliminarProducto(TblProducto tblproducto) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public TblProducto buscarProducto(TblProducto tblproducto) {
		// TODO Auto-generated method stub
		return null;
	}

	
	/*public void actualizarEmpleado(TblProducto tblempleado) {
		// TODO Auto-generated method stub
		
	}*/

} //fin de la clase....

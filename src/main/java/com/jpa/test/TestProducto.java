package com.jpa.test;

import java.util.Date;
import java.util.List;

import java.text.SimpleDateFormat;

import com.jpa.dao.ClassCrudProductoImp;
import com.jpa.modelo.TblProducto;

public class TestProducto {

	public static void main(String[] args) {
		//realizamos la respectiva instancia...
		ClassCrudProductoImp crud=new ClassCrudProductoImp();
		TblProducto emp=new TblProducto();
		  //insertamos datos....
		
		emp.setNOMBRET2("Libros");
		emp.setPRECIOT2(25.2);
		emp.setCANTIDADT2(20.0);
		emp.setNROLOTET2("25985");
		emp.setDESCRIPCIONT2("siglo XVII");
		emp.setESTADOT2("Disponible");
		Date fecha=new Date();
		 Date fechasql=new Date(fecha.getTime());
		emp.setFECHAFABRIT2(fechasql);
		emp.setFECHAVENCIMT2(fechasql);
		
	
		//invocamos el metodo registrar...
		crud.registrarProducto(emp);
		//enviamos mensaje por pantalla
		System.out.println("datos registrados en BD ****");
		
	/*	// *********testeando el listado.....
		List<TblProducto> listaempleado=crud.listadoEmpleado();
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		 //aplicamos un bucle....
		for(TblProducto lista:listaempleado){
			//imprimimos por pantalla
			System.out.println("nombre "+lista.getNombre()+
					" apellido "+lista.getApellido()+" dni "+
					lista.getDni()+" email "+lista.getEmail()+
					" sexo "+lista.getSexo()
				+" telefono "+lista.getTelf()+
					" fechanaci "+sdf.format(lista.getFechanac()));
		} //fin del bucle for....*/

	} //fin del metodo principal.....

} //fin de la clase....

package com.jpa.interfaces;

import java.util.List;

import com.jpa.modelo.TblProducto;

public interface IProducto {
//declaramos los respectivos metodos...
	void registrarProducto(TblProducto tblproducto);
	
	void eliminarProducto(TblProducto tblproducto);
	List<TblProducto> listadoProducto();
	TblProducto buscarProducto(TblProducto tblproducto);
	
} //fin de la interface.....

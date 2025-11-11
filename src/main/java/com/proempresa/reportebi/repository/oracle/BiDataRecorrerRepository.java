package com.proempresa.reportebi.repository.oracle;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.proempresa.reportebi.entity.sql.BiDatosRecorrer;

@Repository
public interface BiDataRecorrerRepository  extends JpaRepository<BiDatosRecorrer, Long>{

	BiDatosRecorrer findByDni(String dni);
	List<BiDatosRecorrer> findByIndEstado( String indEstado);
	BiDatosRecorrer findByIdData(Long idData);
	
}

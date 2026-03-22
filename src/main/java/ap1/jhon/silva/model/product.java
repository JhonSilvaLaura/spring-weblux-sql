package ap1.jhon.silva.model;


import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;
import java.time.LocalDate;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name  ="producto")
public class product {

    @Id
    private Integer id;

    private String nombre;
    private BigDecimal precio;
    private Integer stock;
    private String categoria;
    private String marca;
    private String sku;
    private Boolean activo = true;
    private LocalDate fechaCreacion;
    private String descripcion;
    private BigDecimal valoracion;
}
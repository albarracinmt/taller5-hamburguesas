	package uniandes.dpoo.hamburguesas.mundo;
	
	import java.util.ArrayList;
	
	/**
	 * Un producto ajustado es un producto para el cual el cliente solicitó alguna modificación.
	 */
	public class ProductoAjustado implements Producto
	{
	    /**
	     * El producto base que el cliente sobre el cual el cliente quiere hacer ajustes
	     */
	    private ProductoMenu productoBase;
	
	    /**
	     * La lista de ingrediente que el usuario quiere agregar. El mismo ingrediente puede aparecer varias veces.
	     */
	    private ArrayList<Ingrediente> agregados;
	
	    /**
	     * La lista de ingrediente que el usuario quiere eliminar.
	     */
	    private ArrayList<Ingrediente> eliminados;
	    
	    
	    /**
	     * lista de ingredientes agregados.
	     */
	    
	    private ArrayList<Ingrediente> ingredientesAgregados = new ArrayList<>();
	
	    /**
	     * Construye un nuevo producto ajustado a partir del producto base y sin modificaciones
	     * @param productoBase El producto base que se va a ajustar
	     */
	    public ProductoAjustado( ProductoMenu productoBase )
	    {
	        this.productoBase = productoBase;
	        agregados = new ArrayList<Ingrediente>( );
	        eliminados = new ArrayList<Ingrediente>( );
	    }
	
	    @Override
	    public String getNombre( )
	    {
	        return productoBase.getNombre( );
	    }
	
	    /**
	     * Retorna el precio del producto ajustado, que debe ser igual al del producto base, sumándole el precio de los ingredientes adicionales.
	     */
	    @Override
	    public int getPrecio() {
	        int precioBase = productoBase.getPrecio();
	        int adicional = 0;
	        for (Ingrediente i : ingredientesAgregados) {
	            adicional += i.getCostoAdicional();
	        }
	        return precioBase + adicional;
	    }
	    
	    public void agregarIngrediente(Ingrediente ingrediente) {
	        ingredientesAgregados.add(ingrediente);
	    }
	    
	    
	    /**
	     * Genera el texto que debe aparecer en la factura.
	     * 
	     * El texto incluye el producto base, los ingredientes adicionales con su costo, los ingredientes eliminados, y el precio total
	     */

	    @Override
	    public String generarTextoFactura() {
	        return getNombre() + "\t" + getPrecio();
	    }
	
	}

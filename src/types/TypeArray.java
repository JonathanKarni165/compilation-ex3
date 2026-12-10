package types;

/* array NAME = elemType[];                                           */
/* One TypeArray object is created per array declaration, so two      */
/* arrays over the same element type are distinct (compared with ==). */
public class TypeArray extends Type
{
	/* The type of the array's elements (never void) */
	public Type elemType;

	public TypeArray(String name, Type elemType)
	{
		this.name = name;
		this.elemType = elemType;
	}

	@Override
	public boolean isArray() { return true; }
}

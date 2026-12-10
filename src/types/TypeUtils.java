package types;

/* Shared type-compatibility rules used by the semantMe() methods. */
public class TypeUtils
{
	/* Is 'sub' the same class as 'sup', or a direct/indirect subclass of it? */
	public static boolean isSubclass(TypeClass sub, TypeClass sup)
	{
		for (TypeClass c = sub; c != null; c = c.father)
			if (c == sup) return true;
		return false;
	}

	/* Can a value of type 'source' be stored where type 'target' is expected?  */
	/* Used for assignment, variable initializers, return and call arguments.   */
	public static boolean isAssignable(Type target, Type source)
	{
		if (target == null || source == null) return false;

		/* void is not a value: never assignable or comparable */
		if (target == TypeVoid.getInstance() || source == TypeVoid.getInstance()) return false;

		/* exact same type (int, string, or the same class/array declaration) */
		if (target == source) return true;

		/* nil may go into class and array variables only */
		if (source == TypeNil.getInstance())
			return target instanceof TypeClass || target.isArray();

		/* a subclass value may go into a superclass variable */
		if (target instanceof TypeClass && source instanceof TypeClass)
			return isSubclass((TypeClass) source, (TypeClass) target);

		return false;
	}

	/* Do two functions have exactly the same signature? Used for method overriding: */
	/* same return type, same number of parameters, same parameter types in order.   */
	/* Types are compared with ==, so a subclass in place of a parameter is NOT ok.  */
	public static boolean sameSignature(TypeFunction a, TypeFunction b)
	{
		if (a.returnType != b.returnType) return false;

		TypeList x = a.params, y = b.params;
		while (x != null && y != null)
		{
			if (x.head != y.head) return false;
			x = x.tail;
			y = y.tail;
		}

		/* both must end together, otherwise the parameter counts differ */
		return x == null && y == null;
	}

	/* Can 'a = b' be tested for equality? Legal in either direction. */
	public static boolean isComparable(Type a, Type b)
	{
		return isAssignable(a, b) || isAssignable(b, a);
	}
}

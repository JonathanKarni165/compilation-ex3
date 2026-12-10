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

	/* Can 'a = b' be tested for equality? Legal in either direction. */
	public static boolean isComparable(Type a, Type b)
	{
		return isAssignable(a, b) || isAssignable(b, a);
	}
}

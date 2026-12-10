package types;

import java.util.ArrayList;

public class TypeClass extends Type
{
	/*********************************************************************/
	/* If this class does not extend a father class this should be null  */
	/*********************************************************************/
	public TypeClass father;

	/*****************************************************************/
	/* This class's own members (not inherited), in declaration order. */
	/* A field's t is its type; a method's t is its TypeFunction.      */
	/*****************************************************************/
	public ArrayList<TypeClassVarDec> members = new ArrayList<>();

	/****************/
	/* CTROR(S) ... */
	/****************/
	public TypeClass(TypeClass father, String name)
	{
		this.name = name;
		this.father = father;
	}

	@Override
	public boolean isClass() { return true; }

	/* Add a member as soon as its declaration has been checked, so that */
	/* later members (and recursive methods) can refer to it.            */
	public void addMember(String name, Type t)
	{
		members.add(new TypeClassVarDec(t, name));
	}

	/* Look in this class only (not superclasses). Returns null if absent. */
	public Type findOwnMember(String name)
	{
		for (TypeClassVarDec m : members)
			if (m.name.equals(name)) return m.t;
		return null;
	}

	/* Look in this class, then up the superclass chain. Returns null if absent. */
	public Type findMember(String name)
	{
		for (TypeClass c = this; c != null; c = c.father)
		{
			Type t = c.findOwnMember(name);
			if (t != null) return t;
		}
		return null;
	}

	/* May this class declare a FIELD called 'name'?                              */
	/* No if the name is already used by any member of this class or a superclass */
	/* (field or method): no duplicates, and no shadowing.                        */
	public boolean canDeclareField(String name)
	{
		return findMember(name) == null;
	}

	/* May this class declare a METHOD called 'name' with signature 'func'?       */
	/*  - not if this class already has a member with that name (overloading,     */
	/*    or a field and a method sharing a name);                                */
	/*  - if a superclass has that name it must be a method with exactly the      */
	/*    same signature (a legal override); an inherited field is never ok.      */
	public boolean canDeclareMethod(String name, TypeFunction func)
	{
		if (findOwnMember(name) != null)
			return false;

		Type inherited = (father == null) ? null : father.findMember(name);
		if (inherited == null)
			return true;

		return inherited instanceof TypeFunction
			&& TypeUtils.sameSignature(func, (TypeFunction) inherited);
	}

	/* The method 'name' (own or inherited), or null if absent or it is a field. */
	public TypeFunction findMethod(String name)
	{
		Type t = findMember(name);
		return (t instanceof TypeFunction) ? (TypeFunction) t : null;
	}

	/* The type of field 'name' (own or inherited), or null if absent or it is a method. */
	public Type findField(String name)
	{
		Type t = findMember(name);
		return (t == null || t instanceof TypeFunction) ? null : t;
	}
}

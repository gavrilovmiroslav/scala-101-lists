package lists
// Companion class to MyList.  This defines an `apply` method which
// can be used to construct new lists succinctly
object MyList {
  // creates a new list (convenience method)
  def apply[A](items: A*): MyList[A] =
    items.foldRight(MyNil[A](): MyList[A])((cur, res) =>
      MyCons(cur, res))
}

// thrown on invalid operations
case class InvalidOperationException(msg: String) extends Exception(msg)

// This is a basic list trait from which everything else inherits from.
// You should _not_ modify anything within this trait.
sealed trait MyList[A] {
  // The `map` method, described at length in `seq.scala`.
  // Given an existing list, this should return a new list, where
  // each element of the new list is derived by calling the provided
  // function `f` on each element of the old list.  For example:
  //
  // MyList(1, 2, 3).map((i: Int) => i + 1) == MyList(2, 3, 4)
  def map[B](f: A => B): MyList[B]

  // `flatMap` behaves much like `map`, except it requires that
  // the passed function return a list.  These resulting lists
  // are then appended to each other.  It can be thought of
  // performing a `map`, and then finally appending together
  // the results.  For example:
  //
  // MyList(1, 2).flatMap((i: Int) => MyList(i, i + 1))
  //
  // ...should result in:
  //
  // MyList(1, 2, 2, 3)
  def flatMap[B](f: A => MyList[B]): MyList[B]

  // The `filter` method, described at length in `seq.scala`.
  // Given an existing list and a predicate, it will return a
  // new list which contains all elements of the old list that
  // were true according to the provided predicate
  def filter(pred: A => Boolean): MyList[A]

  // Appends two lists together.  For example:
  //
  // MyList(1, 2, 3).append(MyList(8, 9, 10))
  //
  // ...should result in:
  //
  // MyList(1, 2, 3, 8, 9, 10)
  def append(other: MyList[A]): MyList[A]

  // The `foldLeft` method, described at length in `seq.scala`.
  // Given some initial value (`initial`), it will process the
  // list from left to right, incrementally applying the
  // provided function `f`
  def foldLeft[B](initial: B)(f: (B, A) => B): B

  // The `foldRight` method, described at length in `seq.scala`.
  // `foldRight` behaves much like `foldLeft`, except that it
  // processes the list from right to left
  def foldRight[B](initial: B)(f: (A, B) => B): B

  // Takes up to `n` elements from the front of the list.
  // If the list is of length < `n`, then it returns the
  // original list.  For example:
  //
  // MyList(2, 3).take(1) == MyList(2)
  // MyList(2, 3).take(3) == MyList(2, 3)
  def take(n: Int): MyList[A]

  // Drops up to the first `n` elements from the front
  // of the list.  If the list is of length < `n`, then
  // it returns the empty list.  For example:
  //
  // MyList(2, 3).drop(1) == MyList(3)
  // MyList(2, 3).drop(2) == MyList()
  def drop(n: Int): MyList[A]

  // Gets the first element of the list.
  // Throws an `InvalidOperationException` if the list is empty.
  // For example:
  //
  // throw InvalidOperationException("head called on empty list")
  def head: A

  // Gets the tail of the list.
  // For example:
  //
  // MyList(1, 2, 3).tail == MyList(2, 3)
  //
  // If called on an empty list, it throws an `InvalidOperationException`
  def tail: MyList[A]

  // Gets the "init" of a list, which is every element of the list
  // _except_ for the last element.  For example:
  //
  // MyList(1, 2, 3).init == MyList(1, 2)
  //
  // If called on an empty list, it throws an `InvalidOperationException`
  def init: MyList[A]

  // Gets the last element of a list.  For example:
  //
  // MyList(1, 2, 3).last == 3
  //
  // If called on an empty list, it throws an `InvalidOperationException`
  def last: A

  // Returns `Some(head)`, where `head` is the head element of the list.
  // Returns `None` if called on an empty list.  For example:
  //
  // MyList(1, 2, 3).safeHead == Some(1)
  // MyList().safeHead == None
  def safeHead: Option[A]

  // Returns `Some(tail)`, where `tail` is the tail of the list.
  // Returns `None` if called on an empty list.  For example:
  //
  // MyList(1, 2, 3).safeTail == Some(MyList(2, 3))
  // MyList(1).safeTail == Some(MyList())
  // MyList().safeTail == None
  def safeTail: Option[MyList[A]]

  // Returns true if the list is empty, else false.  For example:
  //
  // MyList(1, 2, 3).isEmpty == false
  // MyList().isEmpty == true
  def isEmpty: Boolean

  // Returns the length of the list, i.e., the number of elements
  // contained within.  For example:
  //
  // MyList(1, 2, 3).length == 3
  // MyList().length == 0
  def length: Int
}


// To implement this, you will use the inductive definition of
// a list.  That is, a list is either a cell containing an element and the
// rest of the list, or an empty list.  To be consistent with existing
// documentation on lists, we will call the non-empty case `Cons`, short
// for "construct" for constructing lists.
case class MyCons[A](x: A, xs: MyList[A]) extends MyList[A] {
  // Note: all the methods below are implicitly specialized for
  // non-empty lists, since these are defined on a Cons.

  def map[B](f: A => B): MyList[B] = ???

  def flatMap[B](f: A => MyList[B]): MyList[B] = ???

  def filter(pred: A => Boolean): MyList[A] = ???

  def append(other: MyList[A]): MyList[A] = ???

  def foldLeft[B](initial: B)(f: (B, A) => B): B = ???

  def foldRight[B](initial: B)(f: (A, B) => B): B = ???

  def take(n: Int): MyList[A] = ???

  def drop(n: Int): MyList[A] = ???

  def head: A = ???

  def tail: MyList[A] = ???

  def init: MyList[A] = ???

  def last: A = ???

  def safeHead: Option[A] = ???

  def safeTail: Option[MyList[A]] = ???

  def isEmpty: Boolean = ???

  def length: Int = ???
}

// This is the empty list case, AKA Nil.
case class MyNil[A]() extends MyList[A] {
  // Note: all the methods below are implicitly specialized for
  // empty lists, since these are defined on Nil

  def map[B](f: A => B): MyList[B] = ???

  def flatMap[B](f: A => MyList[B]): MyList[B] = ???

  def filter(pred: A => Boolean): MyList[A] = ???

  def append(other: MyList[A]): MyList[A] = ???

  def foldLeft[B](initial: B)(f: (B, A) => B): B = ???

  def foldRight[B](initial: B)(f: (A, B) => B): B = ???

  def take(n: Int): MyList[A] = ???

  def drop(n: Int): MyList[A] = ???

  def head: A = ???

  def tail: MyList[A] = ???

  def init: MyList[A] = ???

  def last: A = ???

  def safeHead: Option[A] = ???

  def safeTail: Option[MyList[A]] = ???

  def isEmpty: Boolean = ???

  def length: Int = ???
}

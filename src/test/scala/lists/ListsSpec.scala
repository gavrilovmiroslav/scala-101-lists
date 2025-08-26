package lists

class ListsSpec extends munit.FunSuite {
  val l1 = MyList(1, 2, 3)
  val l2 = MyList("moo", "cow", "bull")
  val empty = MyList[Int]()
  val add = (x: Int) => x + 1
  val neighbors = (x: Int) => MyList(x - 1, x, x + 1)

  test("[map/1] map works on empty lists") {
    assertEquals(empty.map(add), empty)
  }

  test("[map/2] map works with numbers") {
    assertEquals(l1.map(add), MyList(2, 3, 4))
  }

  test("[map/3] map works with strings") {
    assertEquals(l2.map((s: String) => s.length), MyList(3, 3, 4))
  }

  test("[flatmap/1] flatmap works on empty lists") {
    assertEquals(empty.flatMap(neighbors), empty)
  }

  test("[flatmap/2] flatmap works on numbers") {
    assertEquals(l1.flatMap(neighbors), MyList(0, 1, 2, 1, 2, 3, 2, 3, 4))
  }

  test("[flatmap/3] flatmap works on strings") {
    assertEquals(l2.flatMap((s: String) => MyList("", s)), MyList("", "moo", "", "cow", "", "bull"))
  }

  test("[filter/1] filter works on empty lists") {
    assertEquals(empty.filter(_ > 5), empty)
  }

  test("[filter/2] filter works with numbers") {
    assertEquals(l1.filter(_ % 2 != 0), MyList(1, 3))
  }

  test("[filter/3] filter works with strings") {
    assertEquals(l2.filter(_.length == 3), MyList("moo", "cow"))
  }

  test("[append/1] append works with empty lists") {
    assertEquals(empty.append(empty), empty)
  }

  test("[append/2] append works with empty and non-empty") {
    assertEquals(empty.append(l1), l1)
    assertEquals(l1.append(empty), l1)
  }

  test("[append/3] append works with two number lists") {
    assertEquals(MyList(1, 2, 3).append(MyList(4, 5, 6)),
      MyList(1, 2, 3, 4, 5, 6))
  }


  val sum = (x: Int, y: Int) => x + y
  val concat = (x: String, y: String) => x + " " + y

  test("[foldLeft/1] fold can concat a list of strings") {
    assertEquals(l2.foldLeft("")(concat), "moocowbull")
  }

  test("[foldLeft/2] fold can add up integers") {
    assertEquals(l1.foldLeft(100)(sum), 100 + 1 + 2 + 3)
  }

  test("[foldLeft/3] fold works with maps as well") {
    val addLenMaps = (old: Map[Int, Int], cur: (Int, String)) => 
      old + (cur._1 -> cur._2.length);

    assertEquals(MyList(1 -> "hello", 2 -> "world")
      .foldLeft(Map[Int, Int]())(addLenMaps), Map(1 -> 4, 2 -> 5))
  }

  // write the same tests for foldRight, it should work the same

  test("[take/1] take shouldn't get anything from an empty list") {
    assertEquals(empty.take(7), empty)
  }

  test("[take/2] take should return as much as possible") {
    assertEquals(l1.take(7), l1)
  }

  test("[take/3] take returns a chunk from the start") {
    assertEquals(l1.take(2), MyList(1, 2))
  }

  test("[drop/1] drop doesn't change an empty list") {
    assertEquals(empty.drop(10), empty)
  }

  test("[drop/2] drop removes elements from the start") {
    assertEquals(l2.drop(2), MyList("bull"))
  }

  test("[drop/3] creates an empty list if whole list is dropped") {
    assertEquals(l1.drop(10), empty)
  }

  test("[head/1] head returns the head of a list") {
    assertEquals(l1.head, 1)
  }

  test("[head/2] head throws if used on an empty list") {
    intercept[InvalidOperationException] {
      empty.head
    }
  }

  test("[tail/1] tail returns the rest of the list except for the head") {
    assertEquals(l1.tail, MyList(2, 3))
  }

  test("[tail/2] tail throws if used on an empty list") {
    intercept[InvalidOperationException] {
      empty.tail
    }
  }
  
  test("[init/1] init returns everything except the last") {
    assertEquals(l2.init, MyList("moo", "cow"))
  }

  test("[init/2] init throws if used on an empty list") {
    intercept[InvalidOperationException] {
      empty.init
    }
  }

  test("[last/1] last returns the last element") {
    assertEquals(l2.last, "bull")
  }

  test("[last/2] last throws if used on an empty list") {
    intercept[InvalidOperationException] {
      empty.last
    }
  }

  test("[safe*/1] safe methods doesn't throw on empty") {
    assertEquals(empty.safeHead, None)
    assertEquals(empty.safeTail, None)
  }

  test("[safe*/2] safe methods return an Option when not empty") {
    assertEquals(l1.safeHead, Some(1))
    assertEquals(l2.safeTail, Some(MyList("cow", "bull")))
  }

  test("[isEmpty/1] empty list is empty") {
    assertEquals(empty.isEmpty, true)
  }

  test("[isEmpty/2] non-empty list is not empty") {
    assertEquals(l1.isEmpty, false)
    assertEquals(l2.isEmpty, false)
  }

  test("[length/1] lengths are different for different lists") {
    assertEquals(empty.length, 0)
    assertEquals(l1.length, 3)
    assertEquals(l1.tail.length, 2)
    assertEquals(l2.init.length, 1)
  }

}

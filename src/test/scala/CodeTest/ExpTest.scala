import chisel3._
import chiseltest._
import org.scalatest.flatspec.AnyFlatSpec
import NewTests._

class CordicExp6Test extends AnyFlatSpec with ChiselScalatestTester {
  behavior of "exp"

  it should "approximate e^x for multiple Q1.4 inputs and report average error" in {
    test(new exp(bw = 6, iter = 6)) { dut =>
      val testInputs = (-100 to -1).map(_.toDouble / 100.0)  // Generates -1.00 to -0.01

      var totalErrorPct = 0.0

      for (x <- testInputs) {
        val q4Input = (x * 16).round.toInt

        // Apply input
        dut.io.in_valid.poke(true.B)
        dut.io.in_x.poke(q4Input.S)
        dut.clock.step(1)
        dut.io.in_valid.poke(false.B)

        // Wait for done
        while (!dut.io.done.peek().litToBoolean) {
          dut.clock.step(1)
        }

        // Read output
        val resultQ4 = dut.io.out_expX.peek().litValue
        val resultFloat = resultQ4.toDouble / 16.0
        val expected = math.exp(x)
        val errorPct = math.abs(resultFloat - expected) / expected * 100.0
        totalErrorPct += errorPct

        println(f"Input: $x%5.2f | Q4: $q4Input%6d | Result: $resultQ4%6d | Approx: $resultFloat%1.6f | Expected: $expected%1.6f | Error%%: $errorPct%2.4f")
      }

      val avgErrorPct = totalErrorPct / testInputs.length
      println(f"\nAverage Error Percentage over ${testInputs.length} points: $avgErrorPct%2.4f%%")
    }
  }
}



class CordicExp8Test extends AnyFlatSpec with ChiselScalatestTester {
  behavior of "exp"

  it should "approximate e^x for multiple Q3.12 inputs" in {
    test(new exp(bw = 8, iter = 6)) { dut =>
      val testInputs = (-100 to -1).map(_.toDouble / 100.0)  // Generates -1.00 to -0.01

      var totalErrorPct = 0.0

      for (x <- testInputs) {
        val q4Input = (x * 64).round.toInt

        // Apply input
        dut.io.in_valid.poke(true.B)
        dut.io.in_x.poke(q4Input.S)
        dut.clock.step(1)
        dut.io.in_valid.poke(false.B)

        // Wait for done
        while (!dut.io.done.peek().litToBoolean) {
          dut.clock.step(1)
        }

        // Read output
        val resultQ4 = dut.io.out_expX.peek().litValue
        val resultFloat = resultQ4.toDouble / 64.0
        val expected = math.exp(x)
        val errorPct = math.abs(resultFloat - expected) / expected * 100.0
        totalErrorPct += errorPct

        println(f"Input: $x%5.2f | Q4: $q4Input%6d | Result: $resultQ4%6d | Approx: $resultFloat%1.6f | Expected: $expected%1.6f | Error%%: $errorPct%2.4f")
      }

      val avgErrorPct = totalErrorPct / testInputs.length
      println(f"\nAverage Error Percentage over ${testInputs.length} points: $avgErrorPct%2.4f%%")
    }
  }
}


class CordicExp12Test extends AnyFlatSpec with ChiselScalatestTester {
  behavior of "exp"

  it should "approximate e^x for multiple Q1.10 inputs" in {
    test(new exp(bw = 12, iter = 6)) { dut =>
      val testInputs = (-100 to -1).map(_.toDouble / 100.0)  // Generates -1.00 to -0.01

      var totalErrorPct = 0.0

      for (x <- testInputs) {
        val q4Input = (x * 1024).round.toInt

        // Apply input
        dut.io.in_valid.poke(true.B)
        dut.io.in_x.poke(q4Input.S)
        dut.clock.step(1)
        dut.io.in_valid.poke(false.B)

        // Wait for done
        while (!dut.io.done.peek().litToBoolean) {
          dut.clock.step(1)
        }

        // Read output
        val resultQ4 = dut.io.out_expX.peek().litValue
        val resultFloat = resultQ4.toDouble / 1024.0
        val expected = math.exp(x)
        val errorPct = math.abs(resultFloat - expected) / expected * 100.0
        totalErrorPct += errorPct

        println(f"Input: $x%5.2f | Q4: $q4Input%6d | Result: $resultQ4%6d | Approx: $resultFloat%1.6f | Expected: $expected%1.6f | Error%%: $errorPct%2.4f")
      }

      val avgErrorPct = totalErrorPct / testInputs.length
      println(f"\nAverage Error Percentage over ${testInputs.length} points: $avgErrorPct%2.4f%%")
    }
  }
}





class CordicExp16Test extends AnyFlatSpec with ChiselScalatestTester {
  behavior of "exp"

  it should "approximate e^x for multiple Q3.12 inputs" in {
    test(new exp(bw = 16, iter = 6)) { dut =>
      val testInputs = (-100 to -1).map(_.toDouble / 100.0)  // Generates -1.00 to -0.01

      var totalErrorPct = 0.0

      for (x <- testInputs) {
        val q4Input = (x * 4096).round.toInt

        // Apply input
        dut.io.in_valid.poke(true.B)
        dut.io.in_x.poke(q4Input.S)
        dut.clock.step(1)
        dut.io.in_valid.poke(false.B)

        // Wait for done
        while (!dut.io.done.peek().litToBoolean) {
          dut.clock.step(1)
        }

        // Read output
        val resultQ4 = dut.io.out_expX.peek().litValue
        val resultFloat = resultQ4.toDouble / 4096.0
        val expected = math.exp(x)
        val errorPct = math.abs(resultFloat - expected) / expected * 100.0
        totalErrorPct += errorPct

        println(f"Input: $x%5.2f | Q4: $q4Input%6d | Result: $resultQ4%6d | Approx: $resultFloat%1.6f | Expected: $expected%1.6f | Error%%: $errorPct%2.4f")
      }

      val avgErrorPct = totalErrorPct / testInputs.length
      println(f"\nAverage Error Percentage over ${testInputs.length} points: $avgErrorPct%2.4f%%")
    }
  }
}

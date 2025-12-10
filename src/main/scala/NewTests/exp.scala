package NewTests


import chisel3._
import chisel3.util._



class expIO(val bw: Int, val iter: Int) extends Bundle {
  val in_valid = Input(Bool())
  val in_x     = Input(SInt(bw.W)) // Q12 input
  val out_expX    = Output(SInt(bw.W)) // Q12 output (approx e^x * K)
  val done     = Output(Bool())
}

// Initial gain K ≈ 1.1182 → Q1.10 = round(1.1182 * 1024) = 1145
// NOTE: Convert decimal values(x) to suedo-decimal values by x*4096, where 4096 is 2^12
// Since the amount of fractional bits is 12
// For Example: Decimal 2.2 converted to Q3.12 will have a pseudo-decimal number of 9011.2 rounded to nearest int
// While -2.2 will be -9011



class exp(val bw: Int, val iter: Int) extends Module {
  val io = IO(new expIO(bw, iter))


  if (bw == 16) { // Q3.12 with 1 sign bit to make 16 bits
    // Internal width with guard bits
    val fracBits = 12
    val iw = bw + 4
    val x = RegInit(0.S(iw.W))
    val y = RegInit(0.S(iw.W))
    val z = RegInit(0.S(iw.W))
    val i = RegInit(0.U(log2Ceil(iter).W)) // log2Ceil finds the min number of bits for val from 0 to iter - 1
    val done = RegInit(false.B)

    // Precomputed atanh(2^-i) in Q12 for i = 1 to 4
    val atanhLUT = VecInit(Seq(
      2248.S(iw.W), // 1) atanh(0.5)
      1046.S(iw.W), // 2) atanh(0.25)
      515.S(iw.W), // 3) atanh(0.125)
      //256.S(iw.W), // 4) atanh(0.0625)
      256.S(iw.W), // 5) Repeat index 4 for improved accuracy 5 also seems to be the sweet spot for now\
      128.S(iw.W),
      64.S(iw.W),
    ))


    val K = 4500.S(iw.W) // 4581 ||
    val invK = 4500.S(iw.W) // 4714 ||

    // Output
    val result = RegInit(0.S(bw.W))
    io.out_expX := result
    io.done := done

    when(io.in_valid) {
      x := K
      y := 0.S
      z := io.in_x.asSInt
      i := 0.U
      done := false.B
    }.elsewhen(!done) {
      val d = Mux(z >= 0.S, 1.S, -1.S)
      val shift = i + 1.U // shifts: 1,2,3,4
      val atanh = atanhLUT(i)

      val x_shift = y >> shift
      val y_shift = x >> shift

      val x_next = x + (d * x_shift)
      val y_next = y + (d * y_shift)
      val z_next = z - (d * atanh)

      x := x_next
      y := y_next
      z := z_next

      when(i === (iter - 1).U) {
        done := true.B
        result := (((x_next + y_next) * invK) >> fracBits).asSInt // Resize to bw
      }.otherwise {
        i := i + 1.U
      }
    }
    // -----------------------------------------------------------------------------------
    //------------------------------------------------------------------------------------

  } else if (bw == 12) { //Q1.10 with 1 sign bit to make 12 bits


    // Internal width with guard bits
    val fracBits = 10
    val iw = bw + 4
    val x = RegInit(0.S(iw.W))
    val y = RegInit(0.S(iw.W))
    val z = RegInit(0.S(iw.W))
    val i = RegInit(0.U(log2Ceil(iter).W)) // log2Ceil finds the min number of bits for val from 0 to iter - 1
    val done = RegInit(false.B)

    // Precomputed atanh(2^-i) in Q12 for i = 1 to 4
    val atanhLUT = VecInit(Seq( // Values are multiplied by 1024
      563.S(iw.W), // 1) atanh(0.5)
      260.S(iw.W), // 2) atanh(0.25)
      129.S(iw.W), // 3) atanh(0.125)
      //64.S(iw.W), // 4) atanh(0.0625)
      64.S(iw.W), // 5)
      32.S(iw.W),
      16.S(iw.W),
    ))

    val K = 1380.S(iw.W) // 1145 || 1380 Yields best
    val invK = 915.S(iw.W) // 916

    // Output
    val result = RegInit(0.S(bw.W))
    io.out_expX := result
    io.done := done

    when(io.in_valid) {
      x := K
      y := 0.S
      z := io.in_x.asSInt
      i := 0.U
      done := false.B
    }.elsewhen(!done) {
      val d = Mux(z >= 0.S, 1.S, -1.S)
      val shift = i + 1.U
      val atanh = atanhLUT(i)

      val x_shift = y >> shift
      val y_shift = x >> shift

      val x_next = x + (d * x_shift)
      val y_next = y + (d * y_shift)
      val z_next = z - (d * atanh)

      x := x_next
      y := y_next
      z := z_next

      when(i === (iter).U) {
        done := true.B
        result := (((x_next + y_next) * invK) >> fracBits).asSInt // Resize to bw
      }.otherwise {
        i := i + 1.U
      }
    }

    // -----------------------------------------------------------------------------------
    //------------------------------------------------------------------------------------

  } else if (bw == 8) { // Q1.6

    // Internal width with guard bits
    val fracBits = 6
    val iw = bw + 4
    val x = RegInit(0.S(iw.W))
    val y = RegInit(0.S(iw.W))
    val z = RegInit(0.S(iw.W))
    val i = RegInit(0.U(log2Ceil(iter).W)) // log2Ceil finds the min number of bits for val from 0 to iter - 1
    val done = RegInit(false.B)

    // Precomputed atanh(2^-i) in Q6 for i = 1 to 4
    val atanhLUT = VecInit(Seq(
      35.S(iw.W), // 1) atanh(0.5)
      16.S(iw.W), // 2) atanh(0.25)
      8.S(iw.W), // 3) atanh(0.125)
      4.S(iw.W), // 4) atanh(0.0625)
      2.S(iw.W), // 5)

    ))

    // Initial gain K ≈ 1.1182 → Q12 = round(1.1182 * 4096) = 4581
    // NOTE: Convert decimal values(x) to suedo-decimal values by x*4096, where 4096 is 2^12
    // Since the amount of fractional bits is 12
    // For Example: Decimal 2.2 converted to Q3.12 will have a pseudo-decimal number of 9011.2 rounded to nearest int
    // While -2.2 will be -9011

    val K = 75.S(iw.W)
    val invK = 65.S(iw.W)

    // Output
    val result = RegInit(0.S(bw.W))
    io.out_expX := result
    io.done := done

    when(io.in_valid) {
      x := K
      y := 0.S
      z := io.in_x.asSInt
      i := 0.U
      done := false.B
    }.elsewhen(!done) {
      val d = Mux(z >= 0.S, 1.S, -1.S)
      val shift = i + 1.U // shifts: 1,2,3,4
      val atanh = atanhLUT(i)

      val x_shift = y >> shift
      val y_shift = x >> shift

      val x_next = x + (d * x_shift)
      val y_next = y + (d * y_shift)
      val z_next = z - (d * atanh)

      x := x_next
      y := y_next
      z := z_next

      when(i === (iter).U) {
        done := true.B
        result := (((x_next + y_next) * invK) >> fracBits).asSInt // Resize to bw
      }.otherwise {
        i := i + 1.U
      }
    }
  } else if (bw == 6) { //Q1.4 with 1 sign bit to make 12 bits

    // Internal width with guard bits
    val fracBits = 4
    val iw = bw + 4
    val x = RegInit(0.S(iw.W))
    val y = RegInit(0.S(iw.W))
    val z = RegInit(0.S(iw.W))
    val i = RegInit(0.U(log2Ceil(iter).W)) // log2Ceil finds the min number of bits for val from 0 to iter - 1
    val done = RegInit(false.B)

    // Precomputed atanh(2^-i) in Q1.4 for i = 1 to 4
    val atanhLUT = VecInit(Seq( // Values are multiplied by 16
      16.S(iw.W), // 1) atanh(0.5)
      8.S(iw.W), // 2) atanh(0.25)
      8.S(iw.W), // 3) atanh(0.125)
      4.S(iw.W), // 4) atanh(0.0625)
      2.S(iw.W), // 5) Repeat index 4 for improved accuracy 5 also seems to be the sweet spot for now
      2.S(iw.W),
      1.S(iw.W),
    ))

    val K = 16.S(iw.W)
    val invK = 14.S(iw.W)

    // Output
    val result = RegInit(0.S(bw.W))
    io.out_expX := result
    io.done := done

    when(io.in_valid) {
      x := K
      y := 0.S
      z := io.in_x.asSInt
      i := 0.U
      done := false.B
    }.elsewhen(!done) {
      val d = Mux(z >= 0.S, 1.S, -1.S)
      val shift = i + 1.U // shifts: 1,2,3,4
      val atanh = atanhLUT(i)

      val x_shift = y >> shift
      val y_shift = x >> shift

      val x_next = x + (d * x_shift)
      val y_next = y + (d * y_shift)
      val z_next = z - (d * atanh)

      x := x_next
      y := y_next
      z := z_next

      when(i === (iter).U) {
        done := true.B
        result := (((x_next + y_next) * invK) >> fracBits).asSInt // Resize to bw
      }.otherwise {
        i := i + 1.U
      }
    }

  }
}

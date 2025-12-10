FIRRTL version 1.2.0
circuit Adder :
  module Adder : @[C:\\Chisel-for-Fundamental-IC\\src\\main\\scala\\NewTests\\AdderProject.scala 9:7]
    input clock : Clock @[C:\\Chisel-for-Fundamental-IC\\src\\main\\scala\\NewTests\\AdderProject.scala 9:7]
    input reset : UInt<1> @[C:\\Chisel-for-Fundamental-IC\\src\\main\\scala\\NewTests\\AdderProject.scala 9:7]
    input io_a : UInt<32> @[C:\\Chisel-for-Fundamental-IC\\src\\main\\scala\\NewTests\\AdderProject.scala 10:14]
    input io_b : UInt<32> @[C:\\Chisel-for-Fundamental-IC\\src\\main\\scala\\NewTests\\AdderProject.scala 10:14]
    output io_sum : UInt<32> @[C:\\Chisel-for-Fundamental-IC\\src\\main\\scala\\NewTests\\AdderProject.scala 10:14]

    node _io_sum_T = add(io_a, io_b) @[C:\\Chisel-for-Fundamental-IC\\src\\main\\scala\\NewTests\\AdderProject.scala 17:18]
    node _io_sum_T_1 = tail(_io_sum_T, 1) @[C:\\Chisel-for-Fundamental-IC\\src\\main\\scala\\NewTests\\AdderProject.scala 17:18]
    io_sum <= _io_sum_T_1 @[C:\\Chisel-for-Fundamental-IC\\src\\main\\scala\\NewTests\\AdderProject.scala 17:10]

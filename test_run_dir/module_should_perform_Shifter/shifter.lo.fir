FIRRTL version 1.2.0
circuit shifter :
  module shifter : @[C:\\Chisel-for-Fundamental-IC\\src\\main\\scala\\NewTests\\CORDIC.scala 100:7]
    input clock : Clock @[C:\\Chisel-for-Fundamental-IC\\src\\main\\scala\\NewTests\\CORDIC.scala 100:7]
    input reset : UInt<1> @[C:\\Chisel-for-Fundamental-IC\\src\\main\\scala\\NewTests\\CORDIC.scala 100:7]
    input io_in : UInt<16> @[C:\\Chisel-for-Fundamental-IC\\src\\main\\scala\\NewTests\\CORDIC.scala 101:14]
    output io_out : UInt<16> @[C:\\Chisel-for-Fundamental-IC\\src\\main\\scala\\NewTests\\CORDIC.scala 101:14]

    node in_sign = bits(io_in, 15, 15) @[C:\\Chisel-for-Fundamental-IC\\src\\main\\scala\\NewTests\\CORDIC.scala 105:22]
    node _T = eq(in_sign, UInt<1>("h1")) @[C:\\Chisel-for-Fundamental-IC\\src\\main\\scala\\NewTests\\CORDIC.scala 108:17]
    node _io_out_T = shr(io_in, 2) @[C:\\Chisel-for-Fundamental-IC\\src\\main\\scala\\NewTests\\CORDIC.scala 109:21]
    node _io_out_T_1 = shl(io_in, 2) @[C:\\Chisel-for-Fundamental-IC\\src\\main\\scala\\NewTests\\CORDIC.scala 112:21]
    node _GEN_0 = mux(_T, _io_out_T, _io_out_T_1) @[C:\\Chisel-for-Fundamental-IC\\src\\main\\scala\\NewTests\\CORDIC.scala 108:25 109:12 112:12]
    io_out <= bits(_GEN_0, 15, 0)

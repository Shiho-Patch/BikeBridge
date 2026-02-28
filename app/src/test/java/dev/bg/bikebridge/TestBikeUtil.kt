package dev.bg.bikebridge

import dev.bg.bikebridge.util.BikeUtil
import dev.bg.bikebridge.util.byteArrayOfInts
import dev.bg.bikebridge.util.ktx.toHexString
import org.junit.Assert.assertEquals
import org.junit.Test

class TestBikeUtil {

    class Shimano {
        @Test
        fun testDecodePasskey() {
            assertEquals(
                "000000",
                BikeUtil.Shimano.decodePasskey(byteArrayOfInts(0x30, 0x30, 0x30, 0x30, 0x30, 0x30))
            )
            assertEquals(
                "123456",
                BikeUtil.Shimano.decodePasskey(byteArrayOfInts(0x31, 0x32, 0x33, 0x34, 0x35, 0x36))
            )
        }

        @Test
        fun testEncodePasskey() {
            assertContentEquals(
                BikeUtil.Shimano.encodePasskey("000000"),
                byteArrayOfInts(0x30, 0x30, 0x30, 0x30, 0x30, 0x30)
            )
            assertContentEquals(
                BikeUtil.Shimano.encodePasskey("123456"),
                byteArrayOfInts(0x31, 0x32, 0x33, 0x34, 0x35, 0x36)
            )
        }
    }

}

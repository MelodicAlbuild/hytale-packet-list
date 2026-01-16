package com.hypixel.hytale.protocol.packets.camera;

import com.hypixel.hytale.protocol.Packet;
import com.hypixel.hytale.protocol.io.ValidationResult;
import io.netty.buffer.ByteBuf;
import java.util.Objects;
import javax.annotation.Nonnull;

public class SetFlyCameraMode implements Packet {
  public static final int PACKET_ID = 283;
  
  public static final boolean IS_COMPRESSED = false;
  
  public static final int NULLABLE_BIT_FIELD_SIZE = 0;
  
  public static final int FIXED_BLOCK_SIZE = 1;
  
  public static final int VARIABLE_FIELD_COUNT = 0;
  
  public static final int VARIABLE_BLOCK_START = 1;
  
  public static final int MAX_SIZE = 1;
  
  public boolean entering;
  
  public int getId() {
    return 283;
  }
  
  public SetFlyCameraMode() {}
  
  public SetFlyCameraMode(boolean entering) {
    this.entering = entering;
  }
  
  public SetFlyCameraMode(@Nonnull SetFlyCameraMode other) {
    this.entering = other.entering;
  }
  
  @Nonnull
  public static SetFlyCameraMode deserialize(@Nonnull ByteBuf buf, int offset) {
    SetFlyCameraMode obj = new SetFlyCameraMode();
    obj.entering = (buf.getByte(offset + 0) != 0);
    return obj;
  }
  
  public static int computeBytesConsumed(@Nonnull ByteBuf buf, int offset) {
    return 1;
  }
  
  public void serialize(@Nonnull ByteBuf buf) {
    buf.writeByte(this.entering ? 1 : 0);
  }
  
  public int computeSize() {
    return 1;
  }
  
  public static ValidationResult validateStructure(@Nonnull ByteBuf buffer, int offset) {
    if (buffer.readableBytes() - offset < 1)
      return ValidationResult.error("Buffer too small: expected at least 1 bytes"); 
    return ValidationResult.OK;
  }
  
  public SetFlyCameraMode clone() {
    SetFlyCameraMode copy = new SetFlyCameraMode();
    copy.entering = this.entering;
    return copy;
  }
  
  public boolean equals(Object obj) {
    SetFlyCameraMode other;
    if (this == obj)
      return true; 
    if (obj instanceof SetFlyCameraMode) {
      other = (SetFlyCameraMode)obj;
    } else {
      return false;
    } 
    return (this.entering == other.entering);
  }
  
  public int hashCode() {
    return Objects.hash(new Object[] { Boolean.valueOf(this.entering) });
  }
}

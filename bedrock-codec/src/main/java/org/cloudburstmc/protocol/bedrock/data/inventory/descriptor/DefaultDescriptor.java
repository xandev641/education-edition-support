package org.cloudburstmc.protocol.bedrock.data.inventory.descriptor;

import lombok.AllArgsConstructor;
import lombok.Value;
import org.cloudburstmc.protocol.bedrock.data.definitions.ItemDefinition;
import org.cloudburstmc.protocol.bedrock.data.inventory.ItemData;

@Value
@AllArgsConstructor
public class DefaultDescriptor implements ItemDescriptor {
    ItemDefinition itemId;
    int auxValue;
    String identifier;

    public DefaultDescriptor(ItemDefinition itemId, int auxValue) {
        this(itemId, auxValue, itemId == null ? null : itemId.getIdentifier());
    }

    @Override
    public ItemDescriptorType getType() {
        return ItemDescriptorType.DEFAULT;
    }

    @Override
    public ItemData.Builder toItem() {
        return ItemData.builder()
                .definition(itemId)
                .damage(auxValue);
    }
}

<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
    <xsl:key name="groups" match="Drug" use="Group"/>
    <xsl:template match="/Medicine">
        <MedicineGrouped>
            <xsl:for-each select="Drug[generate-id() = generate-id(key('groups', Group)[1])]">
                <xsl:element name="{Group}">
                    <xsl:copy-of select="key('groups', Group)"/>
                </xsl:element>
            </xsl:for-each>
        </MedicineGrouped>
    </xsl:template>
</xsl:stylesheet>

#include <gum/gum.h>

#include <stdio.h>

int
main(void)
{
    gum_init_embedded();

    puts("frida-gum-sdk-smoketest: PASS");

    gum_deinit_embedded();

    return 0;
}

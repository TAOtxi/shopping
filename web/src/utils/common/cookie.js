export default {
    set(name, value, attributes = {}) {
        attributes = {
            path: '/',
            ...attributes
        };

        if (attributes.expires instanceof Date) {
            attributes.expires = attributes.expires.toUTCString();
        }

        let updatedCookie = `${encodeURIComponent(name)}=${encodeURIComponent(value)}`;

        for (const [key, value] of Object.entries(attributes)) {
            updatedCookie += `; ${key}`;
            if (value !== true) {
                updatedCookie += `=${value}`;
            }
        }

        document.cookie = updatedCookie;
    },

    get(name) {
        const matches = document.cookie.match(
            new RegExp(`(?:^|; )${name.replace(/([\.$?*|{}$$$$$$\\\/\+^])/g, '\\$1')}=([^;]*)`)
        );
        return matches ? decodeURIComponent(matches[1]) : undefined;
    },

    remove(name) {
        this.set(name, '', {
            'max-age': -1
        });
    }
}
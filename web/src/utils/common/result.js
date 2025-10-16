export default {
    success(msg, code = 200, data = null) {
        return {
            code: code,
            msg: msg || 'Success',
            data: data
        }
    },
    error(msg, code = 404, data = null) {
        return {
            code: code,
            msg: msg || 'Error occurred',
            data: data
        }
    },
}
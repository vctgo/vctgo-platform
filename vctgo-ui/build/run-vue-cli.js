const { spawn } = require('child_process')
const path = require('path')

// node 17及以上默认使用OpenSSL 3,webpack 4打包会报 error:0308010C:digital envelope routines::unsupported
// 这里在支持 --openssl-legacy-provider 的node上自动加上,node 16及以下保持原样
const cli = path.join(__dirname, '..', 'node_modules', '@vue', 'cli-service', 'bin', 'vue-cli-service.js')
const nodeArgs = []
const flags = process.allowedNodeEnvironmentFlags
if (flags && flags.has('--openssl-legacy-provider')) {
  nodeArgs.push('--openssl-legacy-provider')
}
nodeArgs.push(cli, ...process.argv.slice(2))

const child = spawn(process.execPath, nodeArgs, { stdio: 'inherit' })
child.on('error', err => {
  console.error(err)
  process.exit(1)
})
child.on('exit', (code, signal) => {
  if (signal) {
    process.kill(process.pid, signal)
  } else {
    process.exit(code === null ? 1 : code)
  }
})
